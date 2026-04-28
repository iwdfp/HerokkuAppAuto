package tests;

import org.testng.annotations.Test;

public class DynamicControlsTest extends BaseTest {

    @Test
    public void checkInputEnabled() {
        dynamicControlsPage.open();
        dynamicControlsPage.clickRemove();
        dynamicControlsPage.waitItsGone();
        dynamicControlsPage.checkCheckbox();
        dynamicControlsPage.checkInputDisabled();
        dynamicControlsPage.clickEnable();
        dynamicControlsPage.waitItsEnabled();
        dynamicControlsPage.checkInputEnabled();
    }
}
