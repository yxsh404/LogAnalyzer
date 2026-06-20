package com.yash.loganalyzer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("access.log"))){
            String line;
            FrequencyTracker ipTracker = new FrequencyTracker();
            VelocityTracker velocityTracker = new VelocityTracker(60, 100);
            while ((line = br.readLine()) != null){
                LogEntry log = LogParser.parseLine(line);
                ipTracker.add(log.ipAddress());
                velocityTracker.add(log.ipAddress(), log.timeStamp());
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
