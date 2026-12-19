package tests;

import listeners.TestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.DroppablePage;

// The listener adds every test to the HTML report and takes screenshots on failure
@Listeners(TestListener.class)
public class DroppableTest extends BaseClass {

    // alwaysRun = true: setup/teardown also run when we only run one group (smoke / regression)
    @BeforeMethod(alwaysRun = true)
    public void runBeforeEachTestMethod() {
        setUp();
        openBaseUrl();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult testResult) {
        tearDown(testResult);
    }

    @Test(groups = {"smoke", "regression"}, description = "Simple Droppable drag and drop")
    public void simpleDroppableTest() {
        new DroppablePage(page).simpleDroppableTest();
    }

    @Test(groups = {"smoke", "regression"}, description = "Droppable accepts only the acceptable draggable")
    public void acceptDroppableTest() {
        new DroppablePage(page).acceptDroppableTest();
    }

    @Test(groups = {"smoke", "regression"}, description = "Prevent Propogation controls greedy drop behavior")
    public void preventPropagationDroppableTest() {
        new DroppablePage(page).preventPropagationDroppableTest();
    }

    @Test(groups = {"smoke", "regression"}, description = "Droppable revert behavior")
    public void revertDroppableTest() {
        new DroppablePage(page).revertDroppableTest();
    }
}
