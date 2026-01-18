package com.example.steps;

import com.example.utils.PlaywrightFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.nio.file.Paths;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {
        logger.info("Starting Scenario: " + scenario.getName());
        String platform = System.getProperty("platform", "android");
        logger.info("Platform set to: " + platform);
        PlaywrightFactory.initDriver(platform);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("Scenario Failed: " + scenario.getName());
            byte[] screenshot = PlaywrightFactory.getPage().screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("test-output/Screenshots/" + scenario.getName().replaceAll(" ", "_") + ".png")));
            scenario.attach(screenshot, "image/png", scenario.getName());
        } else {
            logger.info("Scenario Passed: " + scenario.getName());
        }
        PlaywrightFactory.quit();
    }
}
