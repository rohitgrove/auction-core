package com.auction.auction_core.repository;

import com.auction.auction_core.entity.Lot;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.UUID;

@Repository
public interface LotRepository extends JpaRepository<Lot, UUID> {

    // CRITICAL: Prevent race condition
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT l FROM Lot l WHERE l.id = :id")
    Lot lockLot(@Param("id") UUID id);

    // Lot closing job
    @Query("SELECT l FROM Lot l WHERE l.status = 'closing' AND l.closingAt <= CURRENT_TIMESTAMP")
    List<Lot> findClosingLots();
}