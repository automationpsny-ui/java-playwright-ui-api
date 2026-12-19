package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Mouse;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.BoundingBox;
import org.testng.Assert;
import utils.ConfigReader;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/*
 * DroppablePage: encapsulation for demoqa.com/Interactions/Droppable.
 */
public class DroppablePage extends BaseClass {

    private static final String DROPPABLE_URL = "droppable";
    private static final String SIMPLE_DRAG = "#draggable";
    private static final String SIMPLE_DROP = "#droppable";
    private static final String ACCEPTABLE_DRAG = "#acceptable";
    private static final String ACCEPT_CONTAINER = "#acceptDropContainer";
    private static final String NOT_GREEDY_OUTER = "#notGreedyDropBox";
    private static final String NOT_GREEDY_INNER = "#notGreedyInnerDropBox";
    private static final String GREEDY_OUTER = "#greedyDropBox";
    private static final String GREEDY_INNER = "#greedyDropBoxInner";
    private static final String REVERTABLE_DRAG = "#revertable";
    private static final String NOT_REVERTABLE_DRAG = "#notRevertable";
    private static final String REVERT_DROP = "#droppable";

    public DroppablePage(Page page) {
        super(page);
    }

    private void helper_openDroppablePage() {
        openUrl(ConfigReader.get("base.url") + DROPPABLE_URL);
        assertThat(page).hasTitle("demosite");
        assertThat(page.locator("#droppableExample")).isVisible();
    }

    private void helper_openDroppableTab(String tabName) {
        page.getByRole(AriaRole.TAB,
                new Page.GetByRoleOptions().setName(tabName).setExact(true)).click();
    }

    private Locator helper_activeDroppablePanel() {
        return page.getByRole(AriaRole.TABPANEL);
    }

    private void helper_dragWithMouse(Locator source, Locator target) {
        assertThat(source).hasClass(Pattern.compile("ui-draggable"));
        assertThat(target).hasClass(Pattern.compile("ui-droppable"));

        source.scrollIntoViewIfNeeded();
        target.scrollIntoViewIfNeeded();
        BoundingBox sourceBox = source.boundingBox();
        BoundingBox targetBox = target.boundingBox();
        Assert.assertNotNull(sourceBox, "Drag source should be visible");
        Assert.assertNotNull(targetBox, "Drop target should be visible");

        double sourceX = sourceBox.x + sourceBox.width / 2;
        double sourceY = sourceBox.y + sourceBox.height / 2;
        double targetX = targetBox.x + targetBox.width / 2;
        double targetY = targetBox.y + targetBox.height / 2;

        page.mouse().move(sourceX, sourceY);
        page.mouse().down();
        page.mouse().move(targetX, targetY, new Mouse.MoveOptions().setSteps(20));
        page.mouse().up();
    }

    public void simpleDroppableTest() {
        helper_openDroppablePage();
        helper_openDroppableTab("Simple");

        Locator panel = helper_activeDroppablePanel();
        Locator drag = panel.locator(SIMPLE_DRAG);
        Locator drop = panel.locator(SIMPLE_DROP);
        assertThat(drop).containsText("Drop Here");
        helper_dragWithMouse(drag, drop);
        assertThat(drop).containsText("Dropped!");
    }

    public void acceptDroppableTest() {
        helper_openDroppablePage();
        helper_openDroppableTab("Accept");

        Locator panel = helper_activeDroppablePanel();
        Locator container = panel.locator(ACCEPT_CONTAINER);
        Locator drop = container.locator(".drop-box");
        Locator acceptable = panel.locator(ACCEPTABLE_DRAG);
        Locator notAcceptable = container.locator(".drag-box").nth(1);

        helper_dragWithMouse(acceptable, drop);
        assertThat(drop).containsText("Dropped!");

        page.reload();
        helper_openDroppableTab("Accept");
        panel = helper_activeDroppablePanel();
        container = panel.locator(ACCEPT_CONTAINER);
        drop = container.locator(".drop-box");
        notAcceptable = container.locator(".drag-box").nth(1);
        helper_dragWithMouse(notAcceptable, drop);
        assertThat(drop).containsText("Drop here");
    }

    public void preventPropagationDroppableTest() {
        helper_openDroppablePage();
        helper_openDroppableTab("Prevent Propogation");

        Locator panel = helper_activeDroppablePanel();
        Locator drag = panel.locator("#dragBox");
        Locator notGreedyOuter = panel.locator(NOT_GREEDY_OUTER);
        Locator notGreedyInner = panel.locator(NOT_GREEDY_INNER);
        helper_dragWithMouse(drag, notGreedyInner);
        assertThat(notGreedyInner).containsText("Dropped!");
        assertThat(notGreedyOuter).containsText("Dropped!");

        page.reload();
        helper_openDroppableTab("Prevent Propogation");
        panel = helper_activeDroppablePanel();
        drag = panel.locator("#dragBox");
        Locator greedyOuter = panel.locator(GREEDY_OUTER);
        Locator greedyInner = panel.locator(GREEDY_INNER);
        helper_dragWithMouse(drag, greedyInner);
        assertThat(greedyInner).containsText("Dropped!");
        assertThat(greedyOuter).containsText("Outer droppable");
    }

    public void revertDroppableTest() {
        helper_openDroppablePage();
        helper_openDroppableTab("Revert Draggable");

        Locator panel = helper_activeDroppablePanel();
        Locator revertable = panel.locator(REVERTABLE_DRAG);
        Locator notRevertable = panel.locator(NOT_REVERTABLE_DRAG);
        Locator drop = panel.locator(REVERT_DROP);

        double revertableStartX = revertable.boundingBox().x;
        helper_dragWithMouse(revertable, drop);
        assertThat(drop).containsText("Dropped!");
        assertThat(revertable).isVisible();
        page.waitForTimeout(500);
        Assert.assertTrue(revertable.boundingBox().x <= revertableStartX + 20,
                "Will Revert should return to its starting position");

        double notRevertableStartX = notRevertable.boundingBox().x;
        helper_dragWithMouse(notRevertable, drop);
        Assert.assertTrue(notRevertable.boundingBox().x > notRevertableStartX,
                "Not Revert should remain at the drop target");
    }
}
