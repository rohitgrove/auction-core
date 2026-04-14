package com.auction.auction_core.repository;


import com.auction.auction_core.entity.IdempotencyId;
import com.auction.auction_core.entity.IdempotencyKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdempotencyRepository extends JpaRepository<IdempotencyKey, IdempotencyId> {
}