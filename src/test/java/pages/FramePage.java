package pages;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/*
 * FramePage: encapsulation with private String locators.
 */
public class FramePage extends BaseClass {

    // =====================================================================
    // LOCATORS (private: only this class can see them)
    // =====================================================================
    private static final String ALERTS_FRAMES_TEXT = "Alerts, Frame & Windows";
    private static final String FRAMES_TEXT = "Frames";
    private static final String FRAME_1 = "//iframe[@id='frame1']";

    public FramePage(Page page) {
        super(page);
    }

    // =====================================================================
    // PUBLIC page actions
    // =====================================================================

    public void frameValidation() {
        log.info("Opening Alerts, Frame & Windows");
        page.getByText(ALERTS_FRAMES_TEXT, new Page.GetByTextOptions().setExact(true)).click();

        log.info("Opening Frames");
        page.getByText(FRAMES_TEXT, new Page.GetByTextOptions().setExact(true)).click();

        assertThat(page.locator(FRAME_1)).isVisible();
    }
}
