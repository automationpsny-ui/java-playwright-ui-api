package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/*
 * Creates ONE ExtentReports object for the whole test run.
 * The HTML report is written to: reports/ExtentReport.html
 * Open that file in any browser after the run.
 */
public class ExtentManager {

    private static final String REPORT_PATH = "reports/ExtentReport.html";
    private static ExtentReports extent;

    private ExtentManager() {
    }

    public static ExtentReports getReport() {
        // Create the report only the first time (later calls get the same object)
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
            spark.config().setDocumentTitle("DemoQA Test Report");
            spark.config().setReportName("Playwright + TestNG Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            // Shown on the report's dashboard
            extent.setSystemInfo("Browser", ConfigReader.get("browser"));
            extent.setSystemInfo("Headless", ConfigReader.get("headless"));
            extent.setSystemInfo("Base URL", ConfigReader.get("base.url"));
        }
        return extent;
    }
}
