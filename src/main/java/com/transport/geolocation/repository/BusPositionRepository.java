
// BusPositionRepository.java
package com.transport.geolocation.repository;

import com.transport.geolocation.entity.BusPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusPositionRepository extends JpaRepository<BusPosition, Long> {
    Optional<BusPosition> findByBusId(Long busId);
    
    @Query("SELECT bp FROM BusPosition bp JOIN bp.bus b WHERE b.status = 'ACTIVE'")
    List<BusPosition> findAllActivePositions();
}
