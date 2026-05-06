package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CoursePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By powerBiCourse = By.cssSelector("a[href='/ar/courses/power-bi-for-data-analysis']");
    private By subscribePowerBi = By.xpath("(//button[contains(@class,'relative')])[3]");

    public CoursePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public PowerBiCoursePage clickOnPowerBiCourse() {
        wait.until(ExpectedConditions.elementToBeClickable(powerBiCourse));
        driver.findElement(powerBiCourse).click();
        wait.until(ExpectedConditions.urlContains("power-bi-for-data-analysis"));
        return new PowerBiCoursePage(driver);
    }

    public CartPage clickPowerBiSubscribe() {
        wait.until(ExpectedConditions.elementToBeClickable(subscribePowerBi));
        driver.findElement(subscribePowerBi).click();
        return new CartPage(driver);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
