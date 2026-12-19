package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import pages.BaseClass;
import utils.ExtentManager;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Base64;

/*
 * A TestNG LISTENER "listens" to every test and reacts automatically:
 *
 *   onTestStart   -> add the test to the HTML report
 *   onTestSuccess -> mark it PASSED
 *   onTestFailure -> mark it FAILED + take a screenshot
 *   onTestSkipped -> mark it SKIPPED
 *   onFinish      -> write the HTML report to disk
 *
 * The test classes don't need any reporting code. They only add
 *     @Listeners(TestListener.class)
 * above the class.
 */
public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);
    private static final ExtentReports extent = ExtentManager.getReport();

    // The report entry of the test that is running right now
    // (our tests run one after another, so one variable is enough)
    private static ExtentTest currentTest;
    private static ITestResult currentResult;

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();

        // For data provider tests, add the data to the name, e.g. validTextBoxTest [John Doe, ...]
        if (result.getParameters().length > 0) {
            name = name + " " + Arrays.toString(result.getParameters());
        }

        currentTest = extent.createTest(name, result.getMethod().getDescription());
        currentTest.assignCategory(result.getMethod().getGroups());   // smoke / regression
        currentResult = result;
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        currentTest.fail(result.getThrowable());

        // Take a screenshot if the test has a browser page
        Page page = getPage(result);
        if (page == null) {
            return;   // e.g. API tests have no browser
        }

        try {
            Path file = Paths.get("screenshots", result.getName() + "_" + System.currentTimeMillis() + ".png");
            byte[] image = page.screenshot(new Page.ScreenshotOptions().setPath(file).setFullPage(true));
            log.error("Screenshot saved: " + file);

            // Put the picture INSIDE the HTML report (as Base64 text)
            String base64 = Base64.getEncoder().encodeToString(image);
            currentTest.fail("Screenshot at the moment of failure",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        } catch (Exception e) {
            log.warn("Could not take a screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // A test can be skipped before it even started (e.g. setup failed),
        // so create its report entry here if onTestStart did not
        if (currentResult != result) {
            currentTest = extent.createTest(result.getMethod().getMethodName());
            currentResult = result;
        }
        if (result.getThrowable() != null) {
            currentTest.skip(result.getThrowable());
        } else {
            currentTest.skip("Test skipped");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();   // writes reports/ExtentReport.html
        log.info("HTML report written to reports/ExtentReport.html");
    }

    // Gets the Playwright page from the test class (only UI tests extend BaseClass)
    private Page getPage(ITestResult result) {
        Object testClass = result.getInstance();
        if (testClass instanceof BaseClass) {
            return ((BaseClass) testClass).getPage();
        }
        return null;
    }
}
