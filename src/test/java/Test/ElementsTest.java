package Test;
import Page.Elements;
import org.testng.Assert;
import org.testng.annotations.Test;
public class ElementsTest extends BaseTest {
    @Test
    public void checkboxTest() {
        Elements elements=new Elements(driver);
        elements.openCheckboxPage();
        elements.clickCheckbox1();
        Assert.assertTrue(elements.isCheckbox1Selected());
        elements.clickCheckbox2();
        Assert.assertFalse(elements.isCheckbox2Selected());
    }
    @Test
    public void dropdownTest() {
        Elements elements=new Elements(driver);
        elements.openDropdownPage();
        elements.selectOption("Option 1");
        Assert.assertEquals(elements.getSelectedOption(),"Option 1");
    }
}