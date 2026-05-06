package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogInPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By submit = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//p[contains(@class,'text-center')]");
    private By emailErrorMessage = By.xpath("(//p[contains(@class,'text-[red]')])[1]");
    private By passwordErrorMessage = By.xpath("(//p[contains(@class,'text-[red]')])[2]");

    public LogInPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submit));
        driver.findElement(submit).click();
    }

    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        return driver.findElement(errorMessage).getText();
    }

    public String getEmailErrorMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailErrorMessage));
        return driver.findElement(emailErrorMessage).getText();
    }

    public String getPasswordErrorMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorMessage));
        return driver.findElement(passwordErrorMessage).getText();
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
