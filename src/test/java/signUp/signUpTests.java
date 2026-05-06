package signUp;

import org.testng.annotations.*;
import static org.testng.Assert.*;

import base.BaseTests;

// TC3: Verify Sign Up Page URL
public class signUpTests extends BaseTests {
    @Test
    public void signUpTest() {
        var signUpPage = homePage.clickOnSignUpButton();
        assertTrue(signUpPage.getPageUrl().contains("register"), "Wrong URL");
    }

    // TC4: Verify Sign Up with valid data
    @Test
    public void signUpWithValidDataTest() {
        var signUpPage = homePage.clickOnSignUpButton();
        // signUpPage.enterName("Ahmed Ehab");
        signUpPage.enterEmail("ahmed.ehab@example.com");
        signUpPage.selectCountry("مصر");
        signUpPage.selectState("القاهرة");
        signUpPage.selectGender("ذكر");
        signUpPage.enterPhoneNumber("01234567890");
        signUpPage.enterPassword("Password123!!");
        signUpPage.enterConfirmPassword("Password123!!");
        signUpPage.clickTermsAndConditions();
        signUpPage.clickSignUpButton();
        assertEquals(signUpPage.getNameErrorMessage(),"الاسم مطلوب","Wrong error message");
    }
}