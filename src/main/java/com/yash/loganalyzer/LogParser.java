package com.yash.loganalyzer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {
    private static final String LOG_PATTERN = "^([\\d.]+) \\S+ \\S+ \\[([\\w:/]+\\s[+\\-]\\d{4})\\] \"([A-Z]+) (\\S+) [^\"]+\" (\\d{3})";
    private static final Pattern pattern = Pattern.compile(LOG_PATTERN);

    public static LogEntry parseLine(String line){
        Matcher matcher = pattern.matcher(line);
        if (matcher.find()){
            return new LogEntry(
                matcher.group(1),
                matcher.group(2),
                matcher.group(3),
                matcher.group(4),
                matcher.group(5)
            );
        }
        return null;
    }
}
