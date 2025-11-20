// Bus.java
package com.transport.geolocation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "buses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String busNumber;
    
    @Column(nullable = false)
    private String routeNumber;
    
    @Column(nullable = false)
    private String status; // ACTIVE, INACTIVE, MAINTENANCE
    
    private Long driverId;
    
    @Column(name = "last_update")
    private LocalDateTime lastUpdate;
    
    @OneToOne(mappedBy = "bus", cascade = CascadeType.ALL)
    private BusPosition currentPosition;
}