package pages;

/*
 * The drop-down buttons in the top menu of bestbuy.com.
 * Each value knows its POSITION (0 = first button).
 *
 * Public, so tests can use it:
 *     loginPage.openTopMenu(BestBuyMenu.DEALS);
 */
public enum BestBuyMenu {

    SHOP(0),
    DEALS(1),
    SUPPORT_AND_SERVICE(2),
    DISCOVER(3);

    private final int position;

    BestBuyMenu(int position) {
        this.position = position;
    }

    public int getPosition() {
        return position;
    }
}
