package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FramesTest extends BaseTest {

    @Test
    public void checkTextInFrames() {
        framesPage.open();
        framesPage.switchToFrame();
        assertEquals(framesPage.getFrameText(), "Your content goes here.");
    }
}
