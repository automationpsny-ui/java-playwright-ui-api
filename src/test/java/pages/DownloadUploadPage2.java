package pages;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

public class DownloadUploadPage2 extends BaseClass {

    public DownloadUploadPage2(Page page ) {
        super(page);
    }



    private final Locator elementTile = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Elements"));
    private final Locator uploadAndDownloadSection =  page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Upload and Download"));
    private final Locator downloadButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Download"));
    private final Locator choseFile = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File"));


    public void clickOnElementTile() {
        elementTile.click();
    }

    public void clickOnUploadAndDownloadSection() {
        uploadAndDownloadSection.click();
    }


    public void downloadFile(){
        Download download = page.waitForDownload(() -> {
            downloadButton.click();
        });

    }

    public void uploadFile(){
        choseFile.setInputFiles(Paths.get("test file.rtf"));
    }



}
