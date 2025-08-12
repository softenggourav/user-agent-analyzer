package com.softenggourav.uaparser;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class UserAgentAnalyzer {

    // Browser patterns (most specific first)
    private static final Pattern EDGE = Pattern.compile("(?:(?:Edg|Edge|EdgiOS|EdgA))/([\\d.]+)");
    private static final Pattern OPERA = Pattern.compile("(?:OPR|Opera)/([\\d.]+)");
    private static final Pattern SAMSUNG = Pattern.compile("SamsungBrowser/([\\d.]+)");
    private static final Pattern FIREFOX = Pattern.compile("(?:Firefox|FxiOS)/([\\d.]+)");
    private static final Pattern CHROME_IOS = Pattern.compile("CriOS/([\\d.]+)");
    private static final Pattern CHROME = Pattern.compile("Chrome/([\\d.]+)");
    private static final Pattern SAFARI_VERSION = Pattern.compile("Version/([\\d.]+).*Safari/([\\d.]+)");
    private static final Pattern IE = Pattern.compile("MSIE ([\\d.]+)|Trident/.*rv:([\\d.]+)");

    // OS patterns (most specific first)
    private static final Pattern ANDROID = Pattern.compile("Android ([\\d.]+)");
    private static final Pattern IOS_IPHONE = Pattern.compile("iPhone.*?OS ([\\d_]+)");
    private static final Pattern IOS_IPAD = Pattern.compile("iPad.*?OS ([\\d_]+)");
    private static final Pattern MAC_OS = Pattern.compile("Mac OS X ([\\d_\\.]+)");
    private static final Pattern WINDOWS = Pattern.compile("Windows NT ([\\d.]+)");
    private static final Pattern CHROMEOS = Pattern.compile("CrOS [^ ]+ ([\\d.]+)");

    private UserAgentAnalyzer() {}

    public static UserAgentInfo parse(String userAgent) {
        if (userAgent == null) {
            return new UserAgentInfo("Unknown", "", "Unknown", "");
        }
        String ua = userAgent.trim();

        String browserName = "Unknown";
        String browserVersion = "";
        String osName = "Unknown";
        String osVersion = "";

        // Detect OS
        Optional<String> match;
        match = matchGroup(ANDROID, ua, 1);
        if (match.isPresent()) {
            osName = "Android";
            osVersion = match.get();
        } else if ((match = matchGroup(IOS_IPHONE, ua, 1)).isPresent()) {
            osName = "iOS";
            osVersion = normalizeUnderscoreVersion(match.get());
        } else if ((match = matchGroup(IOS_IPAD, ua, 1)).isPresent()) {
            osName = "iPadOS";
            osVersion = normalizeUnderscoreVersion(match.get());
        } else if ((match = matchGroup(CHROMEOS, ua, 1)).isPresent()) {
            osName = "ChromeOS";
            osVersion = match.get();
        } else if ((match = matchGroup(MAC_OS, ua, 1)).isPresent() && !ua.contains("like Mac OS X")) {
            osName = "macOS";
            osVersion = normalizeUnderscoreVersion(match.get());
        } else if ((match = matchGroup(WINDOWS, ua, 1)).isPresent()) {
            String nt = match.get();
            osName = "Windows";
            osVersion = mapWindowsNtVersion(nt);
        } else if (ua.contains("Linux")) {
            osName = "Linux";
            osVersion = "";
        }

        // Detect Browser
        if ((match = matchEither(IE, ua, 1, 2)).isPresent()) {
            browserName = "Internet Explorer";
            browserVersion = match.get();
        } else if ((match = matchGroup(EDGE, ua, 1)).isPresent()) {
            browserName = "Edge";
            browserVersion = match.get();
        } else if ((match = matchGroup(OPERA, ua, 1)).isPresent()) {
            browserName = "Opera";
            browserVersion = match.get();
        } else if ((match = matchGroup(SAMSUNG, ua, 1)).isPresent()) {
            browserName = "Samsung Internet";
            browserVersion = match.get();
        } else if ((match = matchGroup(FIREFOX, ua, 1)).isPresent()) {
            browserName = "Firefox";
            browserVersion = match.get();
        } else if ((match = matchGroup(CHROME_IOS, ua, 1)).isPresent()) {
            browserName = "Chrome";
            browserVersion = match.get();
        } else if ((match = matchGroup(CHROME, ua, 1)).isPresent() && !ua.contains("OPR/") && !ua.contains("Edg") && !ua.contains("SamsungBrowser")) {
            browserName = "Chrome";
            browserVersion = match.get();
        } else {
            Matcher safari = SAFARI_VERSION.matcher(ua);
            if (safari.find()) {
                browserName = "Safari";
                browserVersion = safari.group(1);
            } else if (ua.contains("Safari") && ua.contains("AppleWebKit") && !ua.contains("Chrome") && !ua.contains("Chromium")) {
                browserName = "Safari";
                browserVersion = "";
            }
        }

        return new UserAgentInfo(osName, osVersion, browserName, browserVersion);
    }

    private static Optional<String> matchGroup(Pattern pattern, String input, int group) {
        Matcher m = pattern.matcher(input);
        if (m.find()) {
            return Optional.ofNullable(m.group(group));
        }
        return Optional.empty();
    }

    private static Optional<String> matchEither(Pattern pattern, String input, int firstGroup, int secondGroup) {
        Matcher m = pattern.matcher(input);
        if (m.find()) {
            String a = m.group(firstGroup);
            String b = m.group(secondGroup);
            return Optional.ofNullable(a != null ? a : b);
        }
        return Optional.empty();
    }

    private static String normalizeUnderscoreVersion(String v) {
        return v == null ? "" : v.replace('_', '.');
    }

    private static String mapWindowsNtVersion(String nt) {
        // Map common Windows NT versions to marketing versions
        if (nt == null) return "";
        switch (nt) {
            case "10.0":
                return "10/11"; // Both Win 10 and 11 report NT 10.0
            case "6.3":
                return "8.1";
            case "6.2":
                return "8";
            case "6.1":
                return "7";
            case "6.0":
                return "Vista";
            case "5.1":
                return "XP";
            default:
                return nt;
        }
    }
} 