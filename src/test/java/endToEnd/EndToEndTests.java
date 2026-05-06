package endToEnd;

import base.BaseTests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.*;

public class EndToEndTests extends BaseTests {
    // TC 7 : End-to-End
    @Test
    public void endToEndTest() {

        // Login
        var loginPage = homePage.clickOnLogInButton();
        loginPage.enterEmail("a.e.mohamed877@gmail.com");
        loginPage.enterPassword("P@ssw0rd?!");
        loginPage.clickSubmit();
        System.out.println("After login, URL = " + loginPage.getCurrentUrl());
        System.out.println("After login, title = " + loginPage.getTitle());
        // Select a course
        var coursePage = homePage.clickOnCourses();
        var cartPage = coursePage.clickPowerBiSubscribe();
        assertTrue(cartPage.isPowerBiCourseAppear(), "Power BI course isn't appear in cart");

    }
}
