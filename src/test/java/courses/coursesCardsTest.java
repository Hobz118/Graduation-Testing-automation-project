package courses;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTests;

public class coursesCardsTest extends BaseTests {

    @Test
    public void testCourseCardDetails() {
        var coursePage = homePage.clickOnCourses();
        List<WebElement> cards = coursePage.checkCourseCardDetails();

        for (WebElement card : cards) {
            Assert.assertTrue(coursePage.isCardImageDisplayed(card), "Image missing");
            Assert.assertTrue(coursePage.isCardTitleDisplayed(card), "Title missing");
            Assert.assertTrue(coursePage.isCardInstructorDisplayed(card), "Instructor missing");
            Assert.assertTrue(coursePage.isCardSubscribeButtonDisplayed(card), "Button missing");
        }
    }
}
