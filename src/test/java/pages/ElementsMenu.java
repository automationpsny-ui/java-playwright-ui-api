package pages;

/*
 * The items in the left menu of the "Elements" section on demoqa.com.
 *
 * Each item knows two things:
 *   - its NAME (what you see on the screen)
 *   - its POSITION in the menu (0 = first item)
 *
 * This enum is PUBLIC, so tests can use it:
 *     elementPage.openMenu(ElementsMenu.BUTTONS);
 *
 * Why an enum instead of a number like nth(4)?
 *   - ElementsMenu.BUTTONS is easy to read, "4" is not.
 *   - You can only choose items that exist. A typo will not compile.
 */
public enum ElementsMenu {

    TEXT_BOX("Text Box", 0),
    CHECK_BOX("Check Box", 1),
    RADIO_BUTTON("Radio Button", 2),
    WEB_TABLES("Web Tables", 3),
    BUTTONS("Buttons", 4),
    LINKS("Links", 5),
    BROKEN_LINKS("Broken Links - Images", 6),
    UPLOAD_AND_DOWNLOAD("Upload and Download", 7),
    DYNAMIC_PROPERTIES("Dynamic Properties", 8);

    // Every enum value stores its own name and position
    private final String menuName;
    private final int position;

    // Enum constructor: runs once for each value above
    ElementsMenu(String menuName, int position) {
        this.menuName = menuName;
        this.position = position;
    }

    // Getters: other classes can READ the values but never CHANGE them
    public String getMenuName() {
        return menuName;
    }

    public int getPosition() {
        return position;
    }
}
