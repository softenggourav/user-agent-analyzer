package com.softenggourav.uaparser.cli;

import com.softenggourav.uaparser.UserAgentAnalyzer;
import com.softenggourav.uaparser.UserAgentInfo;

public final class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java -jar user-agent-analyzer.jar \"<user-agent-string>\"");
            System.exit(1);
        }
        String ua = args[0];
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        String os = info.getOsName() + (info.getOsVersion().isEmpty() ? "" : (" " + info.getOsVersion()));
        String browser = info.getBrowserName() + (info.getBrowserVersion().isEmpty() ? "" : (" " + info.getBrowserVersion()));
        System.out.println("OS: " + os);
        System.out.println("Browser: " + browser);
    }
} 