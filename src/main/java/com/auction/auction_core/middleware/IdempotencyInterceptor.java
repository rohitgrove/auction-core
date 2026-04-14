package com.auction.auction_core.middleware;

import com.auction.auction_core.service.IdempotencyService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

@Component
public class IdempotencyInterceptor implements HandlerInterceptor {

    @Autowired
    private IdempotencyService idempotencyService;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        //  Only apply to POST requests
        if (!request.getMethod().equalsIgnoreCase("POST")) {
            return true;
        }

        String key = request.getHeader("Idempotency-Key");

        if (key == null || key.isEmpty()) {
            throw new RuntimeException("idempotency_key_required");
        }

        // ️ TEMP: extracting bidderId (real world: from JWT)
        String bidder = request.getHeader("bidder_id");

        if (bidder == null) {
            throw new RuntimeException("bidder_id_required");
        }

        UUID bidderId = UUID.fromString(bidder);

        //  validate idempotency
        idempotencyService.validate(bidderId, key);

        return true;
    }
}