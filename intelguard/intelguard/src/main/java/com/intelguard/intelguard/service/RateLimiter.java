package com.intelguard.intelguard.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

@Service
public class RateLimiter {

    // 60 second window
    private static final long WINDOW_TIME = 60000;

    // Maximum requests allowed
    private static final int MAX_REQUESTS = 5;

    // One queue per agent
    private final Map<String, Queue<Long>> requestTimes = new HashMap<>();

    /**
     * Returns true if burst activity is detected.
     */
    public boolean isBurst(String agent) {

        long now = System.currentTimeMillis();

        requestTimes.putIfAbsent(agent, new LinkedList<>());

        Queue<Long> queue = requestTimes.get(agent);

        // Add current request
        queue.offer(now);

        // Remove expired requests
        while (!queue.isEmpty()
                && now - queue.peek() > WINDOW_TIME) {

            queue.poll();
        }

        return queue.size() > MAX_REQUESTS;
    }
}
