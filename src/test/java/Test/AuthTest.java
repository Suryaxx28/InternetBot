package Test;
import Page.AuthPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class AuthTest extends BaseTest {
    @Test
    public void validLoginTest() {
        AuthPage authPage=new AuthPage(driver);
        authPage.openLoginPage();
        authPage.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(authPage.getMessage().contains("You logged into a secure area!"));
    }
    @Test
    public void invalidLoginTest() {
        AuthPage authPage=new AuthPage(driver);
        authPage.openLoginPage();
        authPage.login("wrong","wrong");
        Assert.assertTrue(authPage.getMessage().contains("Your username is invalid!"));
    }
    @Test
    public void basicAuthTest() {
        AuthPage authPage=new AuthPage(driver);
        authPage.openBasicAuth("admin", "admin");
        Assert.assertTrue(driver.getPageSource().contains("Congratulations"));
    }
}