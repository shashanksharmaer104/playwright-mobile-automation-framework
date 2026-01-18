package com.example.utils;

import com.microsoft.playwright.*;
import java.util.HashMap;
import java.util.Map;

public class PlaywrightFactory {
    private static ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<Browser> browserThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();

    public static Page initDriver(String platform) {
        Playwright playwright = Playwright.create();
        playwrightThreadLocal.set(playwright);

        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        browserThreadLocal.set(browser);

        BrowserContext context;
        if (platform.equalsIgnoreCase("android")) {
            // Emulate Pixel 5
            context = browser.newContext(new Browser.NewContextOptions()
                .setViewport(393, 851)
                .setUserAgent("Mozilla/5.0 (Linux; Android 11; Pixel 5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/90.0.4430.91 Mobile Safari/537.36")
                .setDeviceScaleFactor(2.75)
                .setIsMobile(true)
                .setHasTouch(true));
        } else if (platform.equalsIgnoreCase("ios")) {
            // Emulate iPhone 12
            context = browser.newContext(new Browser.NewContextOptions()
                .setViewport(390, 844)
                .setUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 14_4 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/14.0.3 Mobile/15E148 Safari/604.1")
                .setDeviceScaleFactor(3.0)
                .setIsMobile(true)
                .setHasTouch(true));
        } else {
            context = browser.newContext();
        }

        contextThreadLocal.set(context);
        Page page = context.newPage();
        pageThreadLocal.set(page);
        return page;
    }

    public static Page getPage() {
        return pageThreadLocal.get();
    }

    public static void quit() {
        if (pageThreadLocal.get() != null) pageThreadLocal.get().close();
        if (contextThreadLocal.get() != null) contextThreadLocal.get().close();
        if (browserThreadLocal.get() != null) browserThreadLocal.get().close();
        if (playwrightThreadLocal.get() != null) playwrightThreadLocal.get().close();
        
        pageThreadLocal.remove();
        contextThreadLocal.remove();
        browserThreadLocal.remove();
        playwrightThreadLocal.remove();
    }
}
