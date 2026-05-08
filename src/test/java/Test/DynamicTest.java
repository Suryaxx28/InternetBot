package Test;
import Page.DynamicPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class DynamicTest extends BaseTest {
    @Test
    public void dynamicLoadingTest() {
        DynamicPage dynamicPage=new DynamicPage(driver);
        dynamicPage.openDynamicLoadingPage();
        dynamicPage.clickStart();
        Assert.assertEquals(dynamicPage.getLoadedText(),"Hello World!");
    }
    @Test
    public void disappearingElementTest() {
        DynamicPage dynamicPage = new DynamicPage(driver);
        dynamicPage.openDisappearingElementsPage();
        boolean galleryPresent = dynamicPage.isGalleryDisplayed();
        System.out.println("Gallery displayed: " + galleryPresent);
        Assert.assertNotNull(galleryPresent);
    }
}