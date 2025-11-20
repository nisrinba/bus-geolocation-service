package com.transport.geolocation.config;

import com.transport.geolocation.dto.BusDTO;
import com.transport.geolocation.service.BusService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final BusService busService;

    @Override
    public void run(String... args) throws Exception {
        // Vérifie si la base est vide
        if(busService.getAllBuses().isEmpty()) {
            busService.createBus(new BusDTO(null, "BUS-101", "R1", "ACTIVE", 1L));
            busService.createBus(new BusDTO(null, "BUS-102", "R2", "INACTIVE", 2L));
            busService.createBus(new BusDTO(null, "BUS-103", "R1", "ACTIVE", 3L));
            System.out.println("Buses initialisés !");
        }
    }
}
