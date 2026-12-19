# DemoQA Playwright Java Automation

Test automation for https://demoqa.com with **Playwright for Java**, **TestNG**, **Log4j2** and **ExtentReports**,
plus API tests for https://restful-api.dev.

## Project structure

```
src/test/java/
├── pages/                  Page objects (private locators + public actions)
│   ├── BaseClass.java        Starts/stops the browser, tracing, ad blocking
│   ├── ElementPage.java      Text Box, Check Box, Radio, Buttons, Web Tables, Links
│   └── DownloadUploadPage.java
├── tests/                  UI tests (TestNG)
│   ├── ElementSectionTest.java   incl. positive + negative data provider tests
│   └── DownloadUploadTest.java
├── api/                    API tests (no browser)
├── listeners/TestListener.java   Report + screenshot on failure
└── utils/
    ├── ConfigReader.java     Reads config.properties
    └── ExtentManager.java    Creates the HTML report
src/test/resources/
├── config.properties       Browser, headless, slowMo, timeout, trace settings
├── log4j2.xml              Logging settings
└── testdata/               Files used by tests (e.g. upload file)
testng.xml                  Full suite (UI + API)
testng-smoke.xml            Smoke suite (only @Test(groups = "smoke"))
```

## Run the tests

```bash
# Full suite (testng.xml)
mvn test

# Smoke tests only
mvn test -DsuiteXmlFile=testng-smoke.xml

# One test class / one test method
mvn test -Dtest=DownloadUploadTest
mvn test -Dtest=ElementSectionTest#buttonsTest

# Change settings without editing config.properties
mvn test -Dheadless=true -DslowMo=0
mvn test -Dbrowser=firefox -Dtrace=always
```

In IntelliJ: right-click `testng.xml` (or a test class) > **Run**.

## After a run

| What | Where |
|---|---|
| HTML report (pass/fail, screenshots) | `reports/ExtentReport.html` (open in a browser) |
| Screenshots of failed tests | `screenshots/` |
| Playwright traces | `traces/` (see below) |
| Log file | `logs/test.log` |
| Downloaded files | `downloads/` |

Open a trace:

```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace traces/<file>.zip"
```

or drag the zip file onto https://trace.playwright.dev

## Useful commands

```bash
# Install Playwright's browsers
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"

# Record clicks and generate code
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://demoqa.com"
```
