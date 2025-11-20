
// BusTrackingResponse.java
package com.transport.geolocation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusTrackingResponse {
    private List<BusPositionDTO> buses;
    private int totalBuses;
    private int activeBuses;
}