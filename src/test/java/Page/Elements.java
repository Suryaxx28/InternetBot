package Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
public class Elements extends BasePage {
    WebDriver driver;
    By checkbox1 = By.xpath("(//input[@type='checkbox'])[1]");
    By checkbox2 = By.xpath("(//input[@type='checkbox'])[2]");
    By dropdown = By.id("dropdown");
    public Elements(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public void openCheckboxPage() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }
    public void clickCheckbox1() {
        driver.findElement(checkbox1).click();
    }
    public void clickCheckbox2() {
        driver.findElement(checkbox2).click();
    }
    public boolean isCheckbox1Selected() {
        return driver.findElement(checkbox1).isSelected();
    }
    public boolean isCheckbox2Selected() {
        return driver.findElement(checkbox2).isSelected();
    }
    public void openDropdownPage() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
    }
    public void selectOption(String value) {
        Select select=new Select(driver.findElement(dropdown));
        select.selectByVisibleText(value);
    }
    public String getSelectedOption() {
        Select select=new Select(driver.findElement(dropdown));
        return select.getFirstSelectedOption().getText();
    }
}