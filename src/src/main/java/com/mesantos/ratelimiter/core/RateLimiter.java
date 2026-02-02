package com.mesantos.ratelimiter.core;

/**
 * This is the interface for all rate-limiting implementations
 * Every algorithm that is implemented will need to use these methods
 * to access information on how the algorithm performed.
 *
 */
public interface RateLimiter {
     boolean  isRequestAllowed();

     RateLimitResult requestDetails();

}
