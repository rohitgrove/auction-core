package com.auction.auction_core.repository;

import com.auction.auction_core.entity.Bid;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BidRepository extends JpaRepository<Bid, UUID> {

    // Proxy bidding
    @Query("SELECT b FROM Bid b WHERE b.lotId = :lotId AND b.maxAmount > :current")
    List<Bid> findActiveProxies(UUID lotId, Long current);

    // Bid history
    List<Bid> findByLotIdOrderByPlacedAtDesc(UUID lotId);
}