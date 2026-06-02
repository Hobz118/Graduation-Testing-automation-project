package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CoursePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By powerBiCourse = By.cssSelector("a[href='/ar/courses/power-bi-for-data-analysis']");
    private By subscribePowerBi = By.xpath("(//button[contains(@class,'relative')])[2]");
    private By courseCard = By.xpath("//div[contains(@class,'flex min')]");
    private By courseImage = By.xpath(".//img");
    private By courseTitle = By.xpath(".//h2");
    private By courseInstructor = By.xpath(".//h6");
    private By courseSubscribeButton = By.xpath(".//button");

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
        var element = wait.until(ExpectedConditions.elementToBeClickable(subscribePowerBi));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        return new CartPage(driver);
    }

    public List<WebElement> checkCourseCardDetails() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(courseCard));
    }

    public boolean isCardImageDisplayed(WebElement card) {
        return card.findElement(courseImage).isDisplayed();
    }

    public boolean isCardTitleDisplayed(WebElement card) {
        return card.findElement(courseTitle).isDisplayed();
    }

    public boolean isCardInstructorDisplayed(WebElement card) {
        return card.findElement(courseInstructor).isDisplayed();
    }

    public boolean isCardSubscribeButtonDisplayed(WebElement card) {
        return card.findElement(courseSubscribeButton).isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }

}
