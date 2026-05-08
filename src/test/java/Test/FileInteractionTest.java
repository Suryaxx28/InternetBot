package Test;
import Page.FileInteraction;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;
public class FileInteractionTest extends BaseTest {
    @Test
    public void fileUploadTest() {
        FileInteraction fileInteraction = new FileInteraction(driver);
        fileInteraction.openUploadPage();
        String filePath = "C:/Users/surya/Downloads/TXT.txt";
        fileInteraction.uploadFile(filePath);
        String uploadedName = fileInteraction.getUploadedFileName();
        System.out.println(uploadedName);
        Assert.assertTrue(uploadedName.contains("TXT.txt"));
    }
    @Test
    public void fileDownloadTest() {
        FileInteraction fileInteraction = new FileInteraction(driver);
        fileInteraction.openDownloadPage();
        fileInteraction.downloadPuppyFile();
        File file = new File("C:/Users/surya/Downloads/TXT.txt");
        Assert.assertTrue(file.exists(), "File download failed");
    }
}