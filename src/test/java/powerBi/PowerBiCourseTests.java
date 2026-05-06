package powerBi;

import static org.testng.Assert.*;
import base.BaseTests;
import org.testng.annotations.Test;

// TC2: Open course details
public class PowerBiCourseTests extends BaseTests {

    @Test
    public void powerBiCourseTest() {
        var coursesPage = homePage.clickOnCourses();
        var powerBiCoursePage = coursesPage.clickOnPowerBiCourse();
        assertTrue(powerBiCoursePage.getPageUrl().contains("power-bi-for-data-analysis"), "Wrong URL");
        assertTrue(powerBiCoursePage.getPageTitle().contains("Power BI"), "Wrong Page Title");
        assertTrue(powerBiCoursePage.isCourseContentDisplayed(), "Course content is not displayed");
    }
}
