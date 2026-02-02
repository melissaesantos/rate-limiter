package com.mesantos.ratelimiter.core;


/**
 * We will continue adding to this config when implementing algorithms.
 * For now this contains what is needed for the Token Bucket Algorithm
 */

public class RateLimiterConfig {
    private final int capacity;
    private final double refillRate;
    private final AlgorithmType type;

    public RateLimiterConfig(int capacity, double refillRate, AlgorithmType type) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.type = type;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRefillRate() {
        return refillRate;
    }

    public AlgorithmType getType() {
        return type;
    }

    public static class Builder {
        private int capacity;
        private double refillRate;
        private AlgorithmType type;

        public Builder capacity(int capacity) {
            this.capacity = capacity;
            return this;
        }

        public Builder refillRate(double refillRate) {
            this.refillRate = refillRate;
            return this;
        }

        public Builder type(AlgorithmType type) {
            this.type = type;
            return this;
        }

        public RateLimiterConfig build() {
            if( capacity <=0){
                throw new IllegalArgumentException("Capacity must be greater than 0");
            }
            if(refillRate <= 0){
                throw new IllegalArgumentException("Refill rate must be greater than 0");
            }
            return new RateLimiterConfig(capacity, refillRate, type);
        }
    }
}
