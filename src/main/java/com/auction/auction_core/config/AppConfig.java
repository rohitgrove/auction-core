package com.auction.auction_core.config;

import com.auction.auction_core.middleware.IdempotencyInterceptor;
import com.auction.auction_core.middleware.RateLimitInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {

    @Autowired
    private IdempotencyInterceptor idempotencyInterceptor;

    @Autowired
    private RateLimitInterceptor rateLimitInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        //  Idempotency check
        registry.addInterceptor(idempotencyInterceptor)
                .addPathPatterns("/api/v1/lots/*/bids");

        //  Rate limiting
        registry.addInterceptor(rateLimitInterceptor)
                .addPathPatterns("/api/v1/lots/*/bids");
    }
}