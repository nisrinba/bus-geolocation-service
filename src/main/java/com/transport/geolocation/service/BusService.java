
// BusService.java
package com.transport.geolocation.service;

import com.transport.geolocation.dto.BusDTO;
import com.transport.geolocation.entity.Bus;
import com.transport.geolocation.repository.BusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BusService {
    
    private final BusRepository busRepository;
    
    @Transactional
    public BusDTO createBus(BusDTO busDTO) {
        Bus bus = new Bus();
        bus.setBusNumber(busDTO.getBusNumber());
        bus.setRouteNumber(busDTO.getRouteNumber());
        bus.setStatus(busDTO.getStatus() != null ? busDTO.getStatus() : "ACTIVE");
        bus.setDriverId(busDTO.getDriverId());
        
        Bus saved = busRepository.save(bus);
        return convertToDTO(saved);
    }
    
    public List<BusDTO> getAllBuses() {
        return busRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public BusDTO getBus(Long id) {
        Bus bus = busRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bus not found: " + id));
        return convertToDTO(bus);
    }
    
    @Transactional
    public BusDTO updateBus(Long id, BusDTO busDTO) {
        Bus bus = busRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bus not found: " + id));
        
        bus.setBusNumber(busDTO.getBusNumber());
        bus.setRouteNumber(busDTO.getRouteNumber());
        bus.setStatus(busDTO.getStatus());
        bus.setDriverId(busDTO.getDriverId());
        
        Bus updated = busRepository.save(bus);
        return convertToDTO(updated);
    }
    
    private BusDTO convertToDTO(Bus bus) {
        return new BusDTO(
            bus.getId(),
            bus.getBusNumber(),
            bus.getRouteNumber(),
            bus.getStatus(),
            bus.getDriverId()
        );
    }
}