# Playwright Java Cucumber Mobile Automation Framework (Enhanced)

This is an advanced mobile web automation framework using Playwright, Java, Cucumber, TestNG, Gradle, ExtentReports, and Log4j2.

## Tech Stack
- **Language**: Java 17
- **Automation Tool**: Playwright
- **BDD Framework**: Cucumber
- **Test Runner**: TestNG
- **Build Tool**: Gradle
- **Reporting**: ExtentReports (Spark)
- **Logging**: Log4j2

## Project Structure
- `src/test/java/com/example/pages`: Page Object Model classes.
- `src/test/java/com/example/steps`: Cucumber step definitions and hooks (with Log4j2 integration).
- `src/test/java/com/example/utils`: Utility classes like `PlaywrightFactory`.
- `src/test/java/com/example/runners`: TestNG test runners (with ExtentReport adapter).
- `src/test/resources/features`: Cucumber feature files.
- `src/test/resources/log4j2.xml`: Logging configuration.
- `src/test/resources/extent.properties`: ExtentReports configuration.

## How to Run

### 1. Run on Emulated Devices
To run tests for Android:
```bash
./gradlew test -Dplatform=android
```

To run tests for iOS:
```bash
./gradlew test -Dplatform=ios
```

## Reports & Logs
- **ExtentReport**: `test-output/SparkReport/ExtentReport.html`
- **Automation Logs**: `logs/automation.log`
- **Screenshots**: `test-output/Screenshots/` (captured automatically on failure)

## Features
- **Advanced Reporting**: Rich HTML reports with ExtentReports.
- **Robust Logging**: Detailed execution logs using Log4j2.
- **Parallel Execution**: Scenarios run in parallel via TestNG.
- **Mobile Emulation**: Built-in support for Android and iOS devices.
- **Real Device Ready**: Easily switch to real devices via ADB or Cloud Grids.
