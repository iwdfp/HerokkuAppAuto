package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class UploadTest extends BaseTest {

    @Test
    public void uploadFile() {
        uploadPage.open();
        uploadPage.loadFile("emptyFile.txt");
        assertEquals(uploadPage.checkUpload(), "emptyFile.txt");
    }
}
