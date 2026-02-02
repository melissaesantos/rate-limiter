package com.mesantos.ratelimiter.core.algorithms;

import com.mesantos.ratelimiter.core.RateLimitResult;
import com.mesantos.ratelimiter.core.RateLimiter;
import com.mesantos.ratelimiter.core.RateLimiterConfig;

/**
 * This is my implementation of the token bucket algorithm for rate limiting.
 * This is a single threaded implementation for learning purposes but will improve later on.
 *
 * How it works:
 * 1. The bucket has a max capacity of tokens
 * 2. Bucket will be refilled at a steady rate
 * 3. Each request consumes one token (will introduce varying costs later)
 * 4. If no tokens are available, request is denied
 */

public class TokenBucketRateLimiter implements RateLimiter {
    private final int capacity;
    private final double refillRate;

    //keeps track of how many tokens there are
    private double tokens;
    //need to track how long it has been since our last refill
    private long lastRefillTime;

    public TokenBucketRateLimiter(RateLimiterConfig config) {
        this.capacity = config.getCapacity();
        this.refillRate = config.getRefillRate();
        this.tokens = capacity;
        this.lastRefillTime = System.nanoTime();

    }


    @Override
    public boolean isRequestAllowed() {
        return tokens > 0;
    }

    @Override
    public RateLimitResult requestDetails() {
        return new RateLimitResult(isRequestAllowed(), (int) tokens, 0);
    }
}
