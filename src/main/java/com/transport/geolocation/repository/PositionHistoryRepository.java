// PositionHistoryRepository.java
package com.transport.geolocation.repository;

import com.transport.geolocation.entity.PositionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PositionHistoryRepository extends JpaRepository<PositionHistory, Long> {
    List<PositionHistory> findByBusIdAndTimestampBetweenOrderByTimestampDesc(
        Long busId, LocalDateTime start, LocalDateTime end
    );
    
    @Modifying
    @Query("DELETE FROM PositionHistory ph WHERE ph.timestamp < :cutoffDate")
    void deleteOldPositions(LocalDateTime cutoffDate);
}