package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/*
 * DemoQaHomePage: encapsulation with private String locators.
 */
public class DemoQaHomePage extends BaseClass {

    // =====================================================================
    // LOCATORS (private: only this class can see them)
    // =====================================================================
    private static final String TOOLSQA_LOGO = "//img[@src='/assets/Toolsqa-DZdwt2ul.jpg']";
    private static final String ALL_LINKS = "//a";
    private static final String BANNER_LINK = "//*[@id='root']/div/div/div[1]/a";
    private static final String ELEMENTS_TEXT = "Elements";

    // On the NEW tab that opens after clicking the banner
    private static final String CERTIFIED_IMAGE = "//img[@src='/static/images/svgs/certified.svg']";
    private static final String TRAINER_TEXT = "//*[@class='enroll__why--trainer']";

    public DemoQaHomePage(Page page) {
        super(page);
    }

    // =====================================================================
    // PUBLIC page actions
    // =====================================================================

    public void siteLogoVisibilityCheck() {
        // assertThat waits until the logo is visible (or fails after the timeout)
        assertThat(page.locator(TOOLSQA_LOGO)).isVisible();
        log.info("Visibility for ToolsQA is passed");
    }

    public void getAllTheLinks() {
        List<String> links = new ArrayList<>();

        for (int i = 0; i < 8; i++) {
            String href = page.locator(ALL_LINKS).nth(i).getAttribute("href");
            links.add(href);
        }
        log.info("First 8 links: " + links);
    }

    public void clickOnBannerLink() throws InterruptedException {
        // The banner opens a NEW tab, so we wait for the popup
        Locator banner = page.locator(BANNER_LINK);
        Page page2 = page.waitForPopup(() -> {
            banner.click();
        });

        page2.waitForLoadState();   // wait for the new tab to load
        assertThat(page2.locator(CERTIFIED_IMAGE)).isVisible();

        log.info("New Page URL: " + page2.url());
        log.info("New Page Title: " + page2.title());

        Locator trainerText = page2.locator(TRAINER_TEXT);
        assertThat(trainerText).isVisible();
    }

    public void checkLinks() {
        page.getByText(ELEMENTS_TEXT).click();

        // Check the first 8 links on the page
        for (int i = 0; i < 8; i++) {
            Locator link = page.locator(ALL_LINKS).nth(i);
            log.info("Link " + i + " visible: " + link.isVisible());
        }
    }
}
