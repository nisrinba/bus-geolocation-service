// BusDTO.java
package com.transport.geolocation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusDTO {
    private Long id;
    private String busNumber;
    private String routeNumber;
    private String status;
    private Long driverId;
}
