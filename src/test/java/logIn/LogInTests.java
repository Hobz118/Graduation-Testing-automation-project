package logIn;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LogInTests extends BaseTests {
    // TC5 : Wrong email and Password
    @Test
    public void wrongEmailAndPasswordLoginTest() {
        var loginPage = homePage.clickOnLogInButton();
        loginPage.enterEmail("ahmed@gmail.com");
        loginPage.enterPassword("12345");
        loginPage.clickSubmit();
        assertEquals(loginPage.getErrorMessage(),"لم يتم العثور على حساب نشط للبيانات المقدمة","Wrong error message");
    }

    // TC6 : Empty Email and Password
    @Test
    public void emptyLogInTest(){
        var loginPage = homePage.clickOnLogInButton();
        loginPage.clickSubmit();
        assertEquals(loginPage.getEmailErrorMessage(),"البريد الإلكتروني مطلوب","Wrong email error message");
        assertEquals(loginPage.getPasswordErrorMessage(),"كلمة المرور مطلوبة","Wrong password error message");
    }
}
