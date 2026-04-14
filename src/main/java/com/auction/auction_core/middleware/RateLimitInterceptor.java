package com.auction.auction_core.middleware;

import com.auction.auction_core.service.RateLimiterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    @Autowired
    private RateLimiterService rateLimiterService;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        if (!request.getMethod().equalsIgnoreCase("POST")) {
            return true;
        }

        try {
            String bidder = request.getHeader("bidder_id");
            String path = request.getRequestURI();

            // Extract lotId from URL
            // /api/v1/lots/{id}/bids
            String[] parts = path.split("/");
            String lotIdStr = parts[4];

            UUID bidderId = UUID.fromString(bidder);
            UUID lotId = UUID.fromString(lotIdStr);

            // ⚡ Apply rate limit
            rateLimiterService.check(bidderId, lotId);

        } catch (Exception e) {
            throw new RuntimeException("rate_limit_exceeded");
        }

        return true;
    }
}