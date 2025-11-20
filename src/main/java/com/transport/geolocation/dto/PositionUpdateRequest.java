
// PositionUpdateRequest.java
package com.transport.geolocation.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PositionUpdateRequest {
    @NotNull(message = "Bus ID is required")
    private Long busId;
    
    @NotNull(message = "Latitude is required")
    private Double latitude;
    
    @NotNull(message = "Longitude is required")
    private Double longitude;
    
    private Double speed;
    private String heading;
    private Double accuracy;
}