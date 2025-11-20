// GeolocationService.java
package com.transport.geolocation.service;

import com.transport.geolocation.dto.*;
import com.transport.geolocation.entity.*;
import com.transport.geolocation.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeolocationService {
    
    private final BusRepository busRepository;
    private final BusPositionRepository positionRepository;
    private final PositionHistoryRepository historyRepository;
    private final SimpMessagingTemplate messagingTemplate;
    
    @Transactional
    public BusPositionDTO updateBusPosition(PositionUpdateRequest request) {
        Bus bus = busRepository.findById(request.getBusId())
            .orElseThrow(() -> new RuntimeException("Bus not found: " + request.getBusId()));
        
        // Mettre à jour ou créer la position actuelle
        BusPosition position = positionRepository.findByBusId(bus.getId())
            .orElse(new BusPosition());
        
        position.setBus(bus);
        position.setLatitude(request.getLatitude());
        position.setLongitude(request.getLongitude());
        position.setSpeed(request.getSpeed());
        position.setHeading(request.getHeading());
        position.setAccuracy(request.getAccuracy());
        position.setTimestamp(LocalDateTime.now());
        
        positionRepository.save(position);
        
        // Sauvegarder dans l'historique
        PositionHistory history = new PositionHistory();
        history.setBusId(bus.getId());
        history.setLatitude(request.getLatitude());
        history.setLongitude(request.getLongitude());
        history.setSpeed(request.getSpeed());
        history.setHeading(request.getHeading());
        history.setTimestamp(LocalDateTime.now());
        historyRepository.save(history);
        
        // Mettre à jour le bus
        bus.setLastUpdate(LocalDateTime.now());
        busRepository.save(bus);
        
        // Envoyer notification WebSocket
        BusPositionDTO dto = convertToDTO(position);
        messagingTemplate.convertAndSend("/topic/bus-positions", dto);
        
        log.info("Position updated for bus: {}", bus.getBusNumber());
        return dto;
    }
    
    public List<BusPositionDTO> getAllActiveBusPositions() {
        return positionRepository.findAllActivePositions().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public BusPositionDTO getBusPosition(Long busId) {
        BusPosition position = positionRepository.findByBusId(busId)
            .orElseThrow(() -> new RuntimeException("Position not found for bus: " + busId));
        return convertToDTO(position);
    }
    
    public List<BusPositionDTO> getBusesByRoute(String routeNumber) {
        List<Bus> buses = busRepository.findByRouteNumber(routeNumber);
        return buses.stream()
            .map(bus -> positionRepository.findByBusId(bus.getId())
                .map(this::convertToDTO)
                .orElse(null))
            .filter(dto -> dto != null)
            .collect(Collectors.toList());
    }
    
    public BusTrackingResponse getTrackingOverview() {
        List<BusPositionDTO> positions = getAllActiveBusPositions();
        int totalBuses = (int) busRepository.count();
        int activeBuses = busRepository.findAllActiveBuses().size();
        
        return new BusTrackingResponse(positions, totalBuses, activeBuses);
    }
    
    @Transactional
    public void cleanOldHistory(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        historyRepository.deleteOldPositions(cutoffDate);
        log.info("Cleaned position history older than {} days", days);
    }
    
    private BusPositionDTO convertToDTO(BusPosition position) {
        Bus bus = position.getBus();
        return new BusPositionDTO(
            bus.getId(),
            bus.getBusNumber(),
            bus.getRouteNumber(),
            position.getLatitude(),
            position.getLongitude(),
            position.getSpeed(),
            position.getHeading(),
            position.getTimestamp(),
            bus.getStatus()
        );
    }
}