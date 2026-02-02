package com.mesantos.ratelimiter.core;

public record RateLimitResult(boolean allowed, long remainingTokens, long retryAfterSeconds) {

    @Override
    public String toString() {
        return "Result {" +
                "allowed=" + allowed +
                ", remainingTokens=" + remainingTokens +
                ", retryAfterSeconds=" + retryAfterSeconds +
                '}';
    }
}
