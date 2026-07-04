package com.example.ratelimiter;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * STARTING POINT for Stage 1 (and beyond).
 *
 * <p>
 * This is a deliberately empty stub: every method throws so your first test
 * fails for the right reason (RED). Drive the real implementation out with
 * tests.
 *
 * <p>
 * You are free to change this class however you like — add fields, change the
 * constructor, extract collaborators, or replace it entirely with a different
 * algorithm as you reach later stages.
 */
public final class FixedWindowRateLimiter implements RateLimiter {

    private final class ClientWindow {
        private long windowStartTime;
        private long requestCount;

        ClientWindow(long windowStartTime) {
            this.windowStartTime = windowStartTime;
            this.requestCount = 0;
        }

        public boolean tryAcquire(long currentTime) {
            synchronized (this) {
                if (currentTime - windowStartTime >= windowNanos) {
                    requestCount = 0;
                    windowStartTime = currentTime;
                }

                if (requestCount < maxRequests) {
                    requestCount++;
                    return true;
                }
                return false;
            }
        }
    }

    private final int maxRequests;
    private final long windowNanos;
    private final TimeSource timeSource;

    private final ConcurrentHashMap<String, ClientWindow> clientWindows;

    public FixedWindowRateLimiter(int maxRequests, Duration window, TimeSource timeSource) {
        if (maxRequests <= 0) {
            throw new IllegalArgumentException("maxRequests must be positive");
        }

        this.maxRequests = maxRequests;

        this.timeSource = Objects.requireNonNull(timeSource, "timeSource");
        Objects.requireNonNull(window, "window");
        this.windowNanos = window.toNanos();

        this.clientWindows = new ConcurrentHashMap<>();
    }

    @Override
    public boolean tryAcquire(String clientId) {
        long currentTime = timeSource.nanoTime();
        ClientWindow clientWindow = clientWindows.get(clientId);

        if (clientWindow == null) {
            clientWindow = clientWindows.computeIfAbsent(clientId, id -> new ClientWindow(currentTime));
        }

        return clientWindow.tryAcquire(currentTime);
    }
}
