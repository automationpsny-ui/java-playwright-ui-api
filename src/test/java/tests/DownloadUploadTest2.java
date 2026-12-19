package tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.DownloadUploadPage2;

public class DownloadUploadTest2 extends BaseClass {

    @BeforeMethod(alwaysRun = true)
    public void runBeforeEachTestMethod() {
        setUp();
        openBaseUrl();   // base.url from config.properties
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult testResult) {
        tearDown(testResult);
    }

@Test
    public void validateDownloadButtonTest(){
        DownloadUploadPage2 downloadUploadPage2 = new DownloadUploadPage2(page);
        downloadUploadPage2.clickOnElementTile();
        downloadUploadPage2.clickOnUploadAndDownloadSection();

        downloadUploadPage2.downloadFile();
    }

    @Test
    public void validateUploadFileTest(){
        DownloadUploadPage2 downloadUploadPage2 = new DownloadUploadPage2(page);
        downloadUploadPage2.clickOnElementTile();
        downloadUploadPage2.clickOnUploadAndDownloadSection();

        downloadUploadPage2.uploadFile();

    }


}
