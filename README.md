# rate-limiter
This is where I will be implementing rate limiters for practice.


## Algorithms:
### Token Bucket:
    Think of this algorithm as a bucket that can accept x amount of tokens. Once there have been 
    x amount of requests no there are no more token in the bucket and we can no longer accept tokens.
    There needs to be a refill rate of y so that we can continue taking in requests. 
    This Algorithm requires a max number of tokens and needs to be refilled at a steady rate. 
    We must also decide how many tokens each request were to cost. 
##### paramters: 

- number of tokens
- refill rate
