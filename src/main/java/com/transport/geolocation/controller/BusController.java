// BusController.java
package com.transport.geolocation.controller;

import com.transport.geolocation.dto.BusDTO;
import com.transport.geolocation.service.BusService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/buses")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Bus Management", description = "API de gestion des bus")
public class BusController {
    
    private final BusService busService;
    
    @PostMapping
    @Operation(summary = "Créer un nouveau bus")
    public ResponseEntity<BusDTO> createBus(@RequestBody BusDTO busDTO) {
        BusDTO created = busService.createBus(busDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    @Operation(summary = "Obtenir tous les bus")
    public ResponseEntity<List<BusDTO>> getAllBuses() {
        List<BusDTO> buses = busService.getAllBuses();
        return ResponseEntity.ok(buses);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un bus par ID")
    public ResponseEntity<BusDTO> getBus(@PathVariable Long id) {
        BusDTO bus = busService.getBus(id);
        return ResponseEntity.ok(bus);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un bus")
    public ResponseEntity<BusDTO> updateBus(
            @PathVariable Long id,
            @RequestBody BusDTO busDTO) {
        BusDTO updated = busService.updateBus(id, busDTO);
        return ResponseEntity.ok(updated);
    }
}