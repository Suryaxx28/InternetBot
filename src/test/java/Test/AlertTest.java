package Test;
import Page.AlertPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class AlertTest extends BaseTest {
    @Test
    public void jsAlertTest() {
        AlertPage alertPage=new AlertPage(driver);
        alertPage.openAlertPage();
        alertPage.JSAlert();
        alertPage.acceptAlert();
        Assert.assertEquals(alertPage.Result(),"You successfully clicked an alert");
    }
    @Test
    public void jsConfirmDismissTest() {
        AlertPage alertPage=new AlertPage(driver);
        alertPage.openAlertPage();
        alertPage.JSConfirm();
        alertPage.dismissAlert();
        Assert.assertEquals(alertPage.Result(),"You clicked: Cancel" );
    }
    @Test
    public void jsPromptTest() {
        AlertPage alertPage=new AlertPage(driver);
        alertPage.openAlertPage();
        alertPage.JSPrompt();
        alertPage.sendAlertText("Surya");
        alertPage.acceptAlert();
        Assert.assertEquals(alertPage.Result(),"You entered: Surya");
    }
}