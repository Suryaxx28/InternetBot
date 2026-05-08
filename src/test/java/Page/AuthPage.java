package Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class AuthPage extends BasePage {
    WebDriver driver;
    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.cssSelector("button[type='submit']");
    By flashMessage = By.id("flash");
    public AuthPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public void openLoginPage() {
        driver.get("https://the-internet.herokuapp.com/login");
    }
    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
    public String getMessage() {
        return driver.findElement(flashMessage).getText();
    }
    public void openBasicAuth(String user, String pass) {
        driver.get("https://" + user + ":" + pass + "@the-internet.herokuapp.com/basic_auth");
    }
}