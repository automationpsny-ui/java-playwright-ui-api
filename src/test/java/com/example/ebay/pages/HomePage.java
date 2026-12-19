package com.example.ebay.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

/**
 * Page Object for the eBay home page.
 *
 * A Page Object keeps all the locators for one page in one place.
 * If eBay changes its layout, you fix the locator here once instead of in every test.
 */
public class HomePage {

    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    // ---------- Locators ----------

    /** The top header area (Sign in, Deals, Brand Outlet, Help & Contact, Sell, ...). */
    public Locator header() {
        return page.locator("header").first();
    }

    /** The eBay logo in the top-left corner. */
    public Locator logo() {
        return page.locator("#gh-logo").first();
    }

    /** The "Search for anything" text box. */
    public Locator searchBox() {
        return page.locator("input[name='_nkw']").first();
    }

    /** The blue "Search" button (eBay has used both ids over time). */
    public Locator searchButton() {
        return page.locator("#gh-search-btn, #gh-btn").first();
    }

    /** The "All Categories" dropdown next to the search box. */
    public Locator categoryDropdown() {
        return page.locator("select#gh-cat").first();
    }

    /** A link in the top header, found by its visible text, e.g. "Deals" or "Help & Contact". */
    public Locator headerLink(String text) {
        return header().getByRole(AriaRole.LINK,
                new Locator.GetByRoleOptions().setName(text)).first();
    }

    /** A link in the category bar under the search box, e.g. "Motors" or "Electronics". */
    public Locator categoryLink(String text) {
        return page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName(text).setExact(true)).first();
    }

    // ---------- Actions ----------

    public HomePage open() {
        page.navigate("https://www.ebay.com/");
        acceptCookiesIfShown();
        return this;
    }

    public void clickHeaderLink(String text) {
        headerLink(text).click();
        page.waitForLoadState();
    }

    public void clickCategory(String text) {
        categoryLink(text).click();
        page.waitForLoadState();
    }

    public void clickLogo() {
        logo().click();
        page.waitForLoadState();
    }

    public SearchResultsPage searchFor(String text) {
        searchBox().fill(text);
        searchButton().click();
        page.waitForLoadState();
        return new SearchResultsPage(page);
    }

    public SearchResultsPage searchByPressingEnter(String text) {
        searchBox().fill(text);
        searchBox().press("Enter");
        page.waitForLoadState();
        return new SearchResultsPage(page);
    }

    public void selectCategory(String visibleLabel) {
        categoryDropdown().selectOption(new SelectOption().setLabel(visibleLabel));
    }

    /** eBay shows a cookie banner in some regions. Click "Accept" if it is there. */
    private void acceptCookiesIfShown() {
        Locator accept = page.locator("#gdpr-banner-accept");
        if (accept.isVisible()) {
            accept.click();
        }
    }
}
