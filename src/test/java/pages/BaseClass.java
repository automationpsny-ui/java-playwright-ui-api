package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.WaitUntilState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import utils.ConfigReader;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class BaseClass {

    protected Logger log = LogManager.getLogger(getClass());

    protected Playwright playwright;
    protected Browser browser;

    protected BrowserContext context;
    protected Page page;

    public BaseClass() {}

    public BaseClass(Page page) {
        this.page = page;
    }

    // The listener (listeners/TestListener) needs the page to take a screenshot on failure
    public Page getPage() {
        return page;
    }

    public void setUp() {
        // All settings come from config.properties (or -D on the command line)
        String browserName = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");
        int slowMo = ConfigReader.getInt("slowMo");
        int timeout = ConfigReader.getInt("timeout");
        int navigationTimeout = ConfigReader.getInt("navigationTimeout");

        log.info("Starting " + browserName + " (headless=" + headless + ", slowMo=" + slowMo + ")");


        playwright = Playwright.create();

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(headless)
                .setSlowMo(slowMo);

        // Pick the browser from the config file
        if (browserName.equalsIgnoreCase("firefox")) {
            browser = playwright.firefox().launch(options);
        } else if (browserName.equalsIgnoreCase("webkit")) {
            browser = playwright.webkit().launch(options);
        } else {
            browser = playwright.chromium().launch(options);
        }

        // Playwright tracing: screenshots + snapshots of everything while the test runs
        context = browser.newContext();
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true));

        blockAds();                 // must run BEFORE the page is created
        page = context.newPage();   // tab, created from the ad-blocking context

        // How long actions (click, fill...) and assertThat(...) wait before failing
        page.setDefaultTimeout(timeout);
        PlaywrightAssertions.setDefaultAssertionTimeout(timeout);

        // Opening a page gets its own (longer) time limit
        page.setDefaultNavigationTimeout(navigationTimeout);

        log.info("Browser is ready");
    }

    public void openUrl(String url) {
        log.info("Opening URL: " + url);

        // DOMCONTENTLOADED = continue as soon as the page's HTML is ready.
        // We don't wait for every image and script to finish ("load"), which on demoqa can take very long.
        page.navigate(url, new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));
    }

    // Opens base.url from config.properties
    public void openBaseUrl() {
        openUrl(ConfigReader.get("base.url"));
    }

    private void blockAds() {
        String baseUrl = ConfigReader.get("base.url");

        // 1. Abort every request that isn't to our website (ads, trackers, ad scripts)
        context.route(
                url -> !url.startsWith(baseUrl),
                route -> route.abort()
        );

        // 2. Hide the leftover empty ad containers and the fixed banner/footer
        context.addInitScript(
                "document.addEventListener('DOMContentLoaded', () => {" +
                        "  const s = document.createElement('style');" +
                        "  s.textContent = '#fixedban, footer, #RightSide_Advertisement, " +
                        "[id^=\"google_ads\"], [id^=\"adplus\"] { display: none !important; }';" +
                        "  document.head.appendChild(s);" +
                        "});"
        );
    }


    public void tearDown(ITestResult result) {
        boolean failed = result.getStatus() == ITestResult.FAILURE;

        // Log whether the test passed or failed
        if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("PASSED: " + result.getName());
        } else if (failed) {
            log.error("FAILED: " + result.getName() + " -> " + result.getThrowable().getMessage());
        } else if (result.getStatus() == ITestResult.SKIP) {
            // A test is SKIPPED when something before it failed, e.g. @BeforeMethod
            log.warn("SKIPPED: " + result.getName()
                    + (result.getThrowable() != null ? " -> " + result.getThrowable().getMessage() : ""));
        }

        if (context != null) {
            // trace=always -> save every trace, trace=failure -> save failed AND skipped tests
            boolean passed = result.getStatus() == ITestResult.SUCCESS;
            boolean saveTrace = ConfigReader.get("trace").equalsIgnoreCase("always") || !passed;

            if (saveTrace) {
                // Time stamp in the name, so data provider runs don't overwrite each other
                String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
                Path tracePath = Paths.get("traces", result.getName() + "_" + time + ".zip");

                context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));
                log.info("Trace saved: " + tracePath);
            } else {
                context.tracing().stop();   // stop without saving
            }
            context.close();
        }
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        log.info("Browser closed");
    }

}
