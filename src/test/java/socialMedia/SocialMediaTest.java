package socialMedia;

import base.BaseTests;
import org.testng.annotations.*;

import static org.testng.Assert.*;

public class SocialMediaTest extends BaseTests {

    // TC8: Verify Linkedin link
    @Test
    public void linkedInTest() {
        homePage.clickOpenLinkedIn();
        getWindowManager().switchWindow("LinkedIn");
        assertTrue(homePage.getCurrentUrl().contains("linkedin"),
                "URL does not contain LinkedIn");

    }

    // TC9: Verify Facebook link
    @Test
    public void faceBookTest() {
        homePage.clickOpenFaceBook();
        getWindowManager().switchWindow("Facebook");
        assertTrue(homePage.getCurrentUrl().contains("facebook"),
                "URL does not contain Facebook");

    }

    // TC10: Verify Instagram link
    @Test
    public void instaGramTest() {
        homePage.clickOpenInstaGram();
        getWindowManager().switchWindow("Instagram");
        assertTrue(homePage.getCurrentUrl().contains("instagram"),
                "URL does not contain Instagram");

    }
}
