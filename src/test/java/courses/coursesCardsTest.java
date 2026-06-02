package courses;

import java.util.List;

import org.openqa.selenium.WebElement;
import static org.testng.Assert.*;

import org.testng.annotations.Test;

import base.BaseTests;

public class coursesCardsTest extends BaseTests {

    @Test
    public void testCourseCardDetails() {
        var coursePage = homePage.clickOnCourses();
        List<WebElement> cards = coursePage.checkCourseCardDetails();

        for (WebElement card : cards) {
            assertTrue(coursePage.isCardImageDisplayed(card), "Image missing");
            assertTrue(coursePage.isCardTitleDisplayed(card), "Title missing");
            assertTrue(coursePage.isCardInstructorDisplayed(card), "Instructor missing");
            assertTrue(coursePage.isCardSubscribeButtonDisplayed(card), "Button missing");
        }
    }
}
