// BusRepository.java
package com.transport.geolocation.repository;

import com.transport.geolocation.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
    Optional<Bus> findByBusNumber(String busNumber);
    List<Bus> findByStatus(String status);
    List<Bus> findByRouteNumber(String routeNumber);
    
    @Query("SELECT b FROM Bus b WHERE b.status = 'ACTIVE'")
    List<Bus> findAllActiveBuses();
}