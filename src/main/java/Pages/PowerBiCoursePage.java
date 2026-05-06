package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PowerBiCoursePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By courseContent = By.cssSelector("div#content");

    public PowerBiCoursePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public String getPageUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isCourseContentDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(courseContent)).isDisplayed();
    }
}
