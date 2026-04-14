package com.auction.auction_core.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
public class RateLimiterService {

    @Autowired private StringRedisTemplate redis;

    public void check(UUID bidderId, UUID lotId) {

        String key = "rate:" + bidderId + ":" + lotId;

        Long count = redis.opsForValue().increment(key);

        if (count == 1) {
            redis.expire(key, Duration.ofMinutes(1));
        }

        if (count > 10) {
            throw new RuntimeException("rate_limit_exceeded");
        }
    }
}