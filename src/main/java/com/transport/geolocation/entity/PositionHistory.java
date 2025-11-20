
// PositionHistory.java
package com.transport.geolocation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "position_history", indexes = {
    @Index(name = "idx_bus_timestamp", columnList = "bus_id,timestamp")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PositionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "bus_id", nullable = false)
    private Long busId;
    
    @Column(nullable = false)
    private Double latitude;
    
    @Column(nullable = false)
    private Double longitude;
    
    private Double speed;
    
    private String heading;
    
    @Column(nullable = false)
    private LocalDateTime timestamp;
}
