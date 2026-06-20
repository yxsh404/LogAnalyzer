package com.yash.loganalyzer;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class VelocityTracker {
    private static final DateTimeFormatter LOG_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MMM/yyyy:HH:mm:ss Z", Locale.ENGLISH);

    private final Map<String, Deque<Long>> activeWindows;
    
    private final long windowSizeMillis;
    private final int maxRequestsPerWindow;

    public VelocityTracker(int windowSizeSeconds, int maxRequestsPerWindow){
        this.activeWindows = new HashMap<>();
        this.windowSizeMillis = windowSizeSeconds * 1000L;
        this.maxRequestsPerWindow = maxRequestsPerWindow;
    }

    public boolean add(String ip, String timeStamp){
        long currRequestTime = OffsetDateTime.parse(timeStamp, LOG_TIME_FORMATTER).toInstant().toEpochMilli();
        activeWindows.putIfAbsent(ip, new ArrayDeque<>());
        Deque<Long> queue = activeWindows.get(ip);
        while (!queue.isEmpty() && (currRequestTime - queue.peekFirst() > windowSizeMillis)) queue.pollFirst();
        queue.addLast(currRequestTime);
        return queue.size() < maxRequestsPerWindow;
    }

    public int getCurrentVelocity(String ip) {
        Deque<Long> queue = activeWindows.get(ip);
        return (queue != null) ? queue.size() : 0;
    }
}
