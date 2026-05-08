package Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class AlertPage extends BasePage {
    WebDriver driver;
    By jsAlert=By.xpath("//button[text()='Click for JS Alert']");
    By jsConfirm=By.xpath("//button[text()='Click for JS Confirm']");
    By jsPrompt=By.xpath("//button[text()='Click for JS Prompt']");
    By result=By.id("result");
    public AlertPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public void openAlertPage() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }
    public void JSAlert() {
        driver.findElement(jsAlert).click();
    }
    public void JSConfirm() {
        driver.findElement(jsConfirm).click();
    }
    public void JSPrompt() {
        driver.findElement(jsPrompt).click();
    }
    public String Result() {
        return driver.findElement(result).getText();
    }
}