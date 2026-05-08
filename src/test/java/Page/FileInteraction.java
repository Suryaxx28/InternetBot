package Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class FileInteraction {
    WebDriver driver;
    public FileInteraction(WebDriver driver) {
        this.driver = driver;
    }
    public void openUploadPage() {
        driver.get("https://the-internet.herokuapp.com/upload");
    }
    public void uploadFile(String filePath) {
        driver.findElement(By.id("file-upload")).sendKeys(filePath);
        driver.findElement(By.id("file-submit")).click();
    }
    public String getUploadedFileName() {
        return driver.findElement(By.id("uploaded-files")).getText();
    }
    public void openDownloadPage() {
        driver.get("https://the-internet.herokuapp.com/download");
    }
    public void downloadPuppyFile() {
        driver.findElement(
                By.xpath("//a[contains(@href,'txt')]")).click();
    }
}