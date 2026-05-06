package home;

import static org.testng.Assert.*;

import base.BaseTests;
import org.testng.annotations.Test;

// TC1: Search for a course
public class HomePageTests extends BaseTests {

    @Test
    public void homePageTest() {
        homePage.enterTextIntoSearchBar("كيف تنضم الي البنك");
        var HowToJoinABank = homePage.clickSearchButton();
        System.out.println(HowToJoinABank.getPageTitle());
        assertTrue(HowToJoinABank.getPageTitle().contains("منصة eyouth التعليمية | كيف تنضم إلى البنك؟"),"Wrong Page");
    }

}
