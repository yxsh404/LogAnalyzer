package com.yash.loganalyzer;

import java.util.HashMap;
import java.util.Map;

public class FrequencyTracker {
    private final Map<String, Integer> freqMap;

    public FrequencyTracker(){
        freqMap = new HashMap<>();
    }
    
    public void add(String key){
        freqMap.put(key, freqMap.getOrDefault(key, 0) + 1);
    }

    public int getFrequency(String key){
        return freqMap.getOrDefault(key, 0);
    }

    public Map<String, Integer> getAll(){
        return freqMap;
    }
}
