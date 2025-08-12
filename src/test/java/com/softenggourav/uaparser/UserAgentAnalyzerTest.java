package com.softenggourav.uaparser;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserAgentAnalyzerTest {

    @Test
    void chromeOnWindows() {
        String ua = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("Windows", info.getOsName());
        assertEquals("10/11", info.getOsVersion());
        assertEquals("Chrome", info.getBrowserName());
        assertEquals("124.0.0.0", info.getBrowserVersion());
    }

    @Test
    void edgeOnWindows() {
        String ua = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36 Edg/124.0.2478.51";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("Windows", info.getOsName());
        assertEquals("10/11", info.getOsVersion());
        assertEquals("Edge", info.getBrowserName());
        assertEquals("124.0.2478.51", info.getBrowserVersion());
    }

    @Test
    void safariOnMac() {
        String ua = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.4 Safari/605.1.15";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("macOS", info.getOsName());
        assertEquals("10.15.7", info.getOsVersion());
        assertEquals("Safari", info.getBrowserName());
        assertEquals("17.4", info.getBrowserVersion());
    }

    @Test
    void chromeOnAndroid() {
        String ua = "Mozilla/5.0 (Linux; Android 14; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.6367.54 Mobile Safari/537.36";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("Android", info.getOsName());
        assertEquals("14", info.getOsVersion());
        assertEquals("Chrome", info.getBrowserName());
        assertEquals("124.0.6367.54", info.getBrowserVersion());
    }

    @Test
    void safariOnIOS() {
        String ua = "Mozilla/5.0 (iPhone; CPU iPhone OS 17_4 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.4 Mobile/15E148 Safari/604.1";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("iOS", info.getOsName());
        assertEquals("17.4", info.getOsVersion());
        assertEquals("Safari", info.getBrowserName());
        assertEquals("17.4", info.getBrowserVersion());
    }

    @Test
    void firefoxOnLinux() {
        String ua = "Mozilla/5.0 (X11; Ubuntu; Linux x86_64; rv:124.0) Gecko/20100101 Firefox/124.0";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("Linux", info.getOsName());
        assertEquals("", info.getOsVersion());
        assertEquals("Firefox", info.getBrowserName());
        assertEquals("124.0", info.getBrowserVersion());
    }

    @Test
    void operaOnWindows() {
        String ua = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36 OPR/109.0.0.0";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("Windows", info.getOsName());
        assertEquals("10/11", info.getOsVersion());
        assertEquals("Opera", info.getBrowserName());
        assertEquals("109.0.0.0", info.getBrowserVersion());
    }

    @Test
    void chromeOnChromeOS() {
        String ua = "Mozilla/5.0 (X11; CrOS x86_64 14541.0.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/93.0.4539.0 Safari/537.36";
        UserAgentInfo info = UserAgentAnalyzer.parse(ua);
        assertEquals("ChromeOS", info.getOsName());
        assertEquals("14541.0.0", info.getOsVersion());
        assertEquals("Chrome", info.getBrowserName());
        assertEquals("93.0.4539.0", info.getBrowserVersion());
    }
} 