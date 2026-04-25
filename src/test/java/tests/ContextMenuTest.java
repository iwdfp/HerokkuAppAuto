package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ContextMenuTest extends BaseTest {

    @Test
    public void acceptAlert() {
        contextMenuPage.open();
        contextMenuPage.contexMenu();
        String alertText = contextMenuPage.alertAccept();
        assertEquals(alertText, "You selected a context menu");
    }
}
