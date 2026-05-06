package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By searchBar = By.xpath("//input[@placeholder='بحث عن الدورات التدريبية']");
    private By searchedText = By.xpath("/html/body/div[2]/nav/div/div[2]/div[2]/div/a");
    private By courses = By.cssSelector("a[class='font-light']");
    private By signUpButton = By.xpath("//a[@href='/ar/auth/register']");
    private By loginButton = By.xpath("//a[@href='/ar/auth/login?redirect=/ar?']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void enterTextIntoSearchBar(String searchText) {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchBar));
        driver.findElement(searchBar).sendKeys(searchText);
    }

    public HowToJoinABankPage clickSearchButton() {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchedText));
        driver.findElement(searchedText).click();
        return new HowToJoinABankPage(driver);

    }

    public CoursePage clickOnCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(courses));
        driver.findElement(courses).click();
        return new CoursePage(driver);
    }

    public SignUpPage clickOnSignUpButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpButton));
        driver.findElement(signUpButton).click();
        return new SignUpPage(driver);
    }

    public LogInPage clickOnLogInButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        driver.findElement(loginButton).click();
        return new LogInPage(driver);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }

}
