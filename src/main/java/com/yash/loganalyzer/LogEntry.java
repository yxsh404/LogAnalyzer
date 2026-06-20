package com.yash.loganalyzer;

public record LogEntry(
    String ipAddress,
    String timeStamp,
    String httpMethod, 
    String endPoint,
    String statusCode
){}