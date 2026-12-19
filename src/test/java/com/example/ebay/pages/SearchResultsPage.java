package com.example.ebay.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

/** Page Object for the eBay search results page (URL contains /sch/). */
public class SearchResultsPage {

    private final Page page;

    public SearchResultsPage(Page page) {
        this.page = page;
    }

    /** Every result card in the results list. */
    public Locator results() {
        return page.locator("ul.srp-results > li");
    }

    /** The titles of the result cards (eBay has used both class names). */
    public Locator resultTitles() {
        return page.locator("ul.srp-results .s-item__title, ul.srp-results .s-card__title");
    }

    /** Returns the first N result titles as plain text. */
    public List<String> firstTitles(int count) {
        return resultTitles().allInnerTexts().stream()
                .map(String::trim)
                .filter(t -> !t.isEmpty() && !t.equalsIgnoreCase("Shop on eBay"))
                .limit(count)
                .toList();
    }
}
