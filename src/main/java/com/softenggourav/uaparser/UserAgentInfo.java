package com.softenggourav.uaparser;

import java.util.Objects;

public final class UserAgentInfo {
    private final String osName;
    private final String osVersion;
    private final String browserName;
    private final String browserVersion;

    public UserAgentInfo(String osName, String osVersion, String browserName, String browserVersion) {
        this.osName = osName;
        this.osVersion = osVersion;
        this.browserName = browserName;
        this.browserVersion = browserVersion;
    }

    public String getOsName() { return osName; }
    public String getOsVersion() { return osVersion; }
    public String getBrowserName() { return browserName; }
    public String getBrowserVersion() { return browserVersion; }

    @Override
    public String toString() {
        return "UserAgentInfo{" +
                "osName='" + osName + '\'' +
                ", osVersion='" + osVersion + '\'' +
                ", browserName='" + browserName + '\'' +
                ", browserVersion='" + browserVersion + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserAgentInfo that = (UserAgentInfo) o;
        return Objects.equals(osName, that.osName)
                && Objects.equals(osVersion, that.osVersion)
                && Objects.equals(browserName, that.browserName)
                && Objects.equals(browserVersion, that.browserVersion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(osName, osVersion, browserName, browserVersion);
    }
} 