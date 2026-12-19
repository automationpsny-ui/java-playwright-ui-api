package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/*
 * LoginPage (bestbuy.com): encapsulation with private String locators.
 */
public class LoginPage extends BaseClass {

    // =====================================================================
    // LOCATORS (private: only this class can see them)
    // =====================================================================

    // Sign in / Create account
    private static final String SIGN_IN_BUTTON =
            "//span[@class='v-p-right-xxs line-clamp font-500 text-3 leading-3 text-brand-tech-white']";
    private static final String CREATE_ACCOUNT_TEXT = "Create Account";
    private static final String CREATE_ACCOUNT_SUBMIT = "//button[@data-track='Create Account']";

    // Create account form
    private static final String FIRST_NAME = "#firstName";
    private static final String LAST_NAME = "#lastName";
    private static final String EMAIL = "#email";
    private static final String PASSWORD = "//input[@id='fld-p1']";
    private static final String CONFIRM_PASSWORD = "//input[@id='reenterPassword']";
    private static final String PHONE = "//input[@id='phone']";
    private static final String ERROR_MESSAGE = "Sorry, something went wrong. Please try again.";
    private static final String ANY_CHECKBOX = "//input[@type='checkbox']";
    private static final String REMEMBER_ME = "#cia-remember-me";

    // Top menu (xpath axes)
    private static final String TOP_MENU_BUTTONS = "//div[@data-testid='menu-container']/child::div/child::button";
    private static final String MENU_ITEM_CONTENT =
            "//div[@class='menu-button-content w-full flex justify-between align-items-center']";

    // Position of each top menu button (0 = first)
    private static final int SHOP_MENU = 0;
    private static final int DEALS_MENU = 1;
    private static final int SUPPORT_AND_SERVICE_MENU = 2;
    private static final int DISCOVER_MENU = 3;

    public LoginPage(Page page) {
        super(page);
    }

    // =====================================================================
    // PRIVATE helper methods
    // =====================================================================

    private void fillField(String locator, String value) {
        log.info("Typing into " + locator);
        page.locator(locator).fill(value);
    }

    private void openTopMenu(int position) {
        log.info("Opening top menu number " + position);
        page.locator(TOP_MENU_BUTTONS).nth(position).click();
    }

    // =====================================================================
    // PUBLIC page actions
    // =====================================================================

    public void createAnAcc() {
        openUrl("https://www.bestbuy.com/");

        page.locator(SIGN_IN_BUTTON).click();
        page.getByText(CREATE_ACCOUNT_TEXT).nth(0).click();

        log.info("Title of the page: " + page.title());
        assertThat(page).hasTitle("Best Buy: Create an Account");

        fillTheForm();

        // Click "Create an Account" so the form is submitted
        page.locator(CREATE_ACCOUNT_SUBMIT).click();
    }

    public void fillTheForm() {
        // Every field uses the same helper (no repeated locator code)
        fillField(FIRST_NAME, "John");
        fillField(LAST_NAME, "Doe");
        fillField(EMAIL, "abc@example.com");
        fillField(PASSWORD, "Abc123");
        fillField(CONFIRM_PASSWORD, "Abc123");
        fillField(PHONE, "2126012122");

        assertThat(page.getByText(ERROR_MESSAGE)).isVisible();

        page.getByRole(AriaRole.BUTTON).click();

        assertThat(page.locator(ANY_CHECKBOX)).not().isChecked();
        assertThat(page.locator(REMEMBER_ME)).isChecked();
    }

    public void dropDowns() {
        page.waitForLoadState();
        openTopMenu(SHOP_MENU);

        // Print the text of the first 18 menu items
        for (int i = 1; i <= 18; i++) {
            String itemLocator = "(" + MENU_ITEM_CONTENT + ")[" + i + "]/child::span";
            String text = page.locator(itemLocator).textContent();
            log.info(i + " String is : " + text);
        }
    }

    // Explain later
    // null means the state doesn't exist
    // browser != null : the browser state exists
    // browser == null : the browser state doesn't exist
}
