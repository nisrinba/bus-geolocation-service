// GeolocationController.java
package com.transport.geolocation.controller;

import com.transport.geolocation.dto.*;
import com.transport.geolocation.service.GeolocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/geolocation")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Geolocation", description = "API de géolocalisation des bus")
public class GeolocationController {
    
    private final GeolocationService geolocationService;
    
    @PostMapping("/update")
    @Operation(summary = "Mettre à jour la position d'un bus")
    public ResponseEntity<BusPositionDTO> updatePosition(
            @Valid @RequestBody PositionUpdateRequest request) {
        BusPositionDTO position = geolocationService.updateBusPosition(request);
        return ResponseEntity.ok(position);
    }
    
    @GetMapping("/positions")
    @Operation(summary = "Obtenir toutes les positions des bus actifs")
    public ResponseEntity<List<BusPositionDTO>> getAllPositions() {
        List<BusPositionDTO> positions = geolocationService.getAllActiveBusPositions();
        return ResponseEntity.ok(positions);
    }
    
    @GetMapping("/positions/{busId}")
    @Operation(summary = "Obtenir la position d'un bus spécifique")
    public ResponseEntity<BusPositionDTO> getBusPosition(@PathVariable Long busId) {
        BusPositionDTO position = geolocationService.getBusPosition(busId);
        return ResponseEntity.ok(position);
    }
    
    @GetMapping("/route/{routeNumber}")
    @Operation(summary = "Obtenir les positions des bus d'une ligne")
    public ResponseEntity<List<BusPositionDTO>> getBusesByRoute(
            @PathVariable String routeNumber) {
        List<BusPositionDTO> positions = geolocationService.getBusesByRoute(routeNumber);
        return ResponseEntity.ok(positions);
    }
    
    @GetMapping("/tracking/overview")
    @Operation(summary = "Vue d'ensemble du suivi de la flotte")
    public ResponseEntity<BusTrackingResponse> getTrackingOverview() {
        BusTrackingResponse overview = geolocationService.getTrackingOverview();
        return ResponseEntity.ok(overview);
    }
}