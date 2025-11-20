// BusPositionDTO.java
package com.transport.geolocation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusPositionDTO {
    private Long busId;
    private String busNumber;
    private String routeNumber;
    private Double latitude;
    private Double longitude;
    private Double speed;
    private String heading;
    private LocalDateTime timestamp;
    private String status;
}