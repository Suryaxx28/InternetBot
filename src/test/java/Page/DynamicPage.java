package Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class DynamicPage extends BasePage {
    WebDriver driver;
    By startButton=By.xpath("//button[text()='Start']");
    By finishText=By.id("finish");
    By galleryLink=By.linkText("Gallery");
    public DynamicPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public void openDynamicLoadingPage() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
    }
    public void clickStart() {
        driver.findElement(startButton).click();
    }
    public String getLoadedText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishText));
        return driver.findElement(finishText).getText();
    }
    public void openDisappearingElementsPage() {
        driver.get("https://the-internet.herokuapp.com/disappearing_elements");
    }
    public boolean isGalleryDisplayed() {
        try {
            return driver.findElement(By.linkText("Gallery")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void refreshPage() {
        driver.navigate().refresh();
    }
}