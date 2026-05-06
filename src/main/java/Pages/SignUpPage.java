package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By country = By.xpath("(//select)[1]");
    private By state = By.xpath("(//select)[2]");
    private By gender = By.xpath("(//select)[3]");
    private By phoneNumberField = By.id("phone");
    private By passwordField = By.id("password");
    private By confirmPasswordField = By.id("confirm_password");
    private By termsAndConditions = By.id("terms");
    private By signUpButton = By.xpath("//button[@type='submit']");
    private By nameErrorMessage = By.xpath("//p[contains(text(),'الاسم مطلوب')]");

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public String getPageUrl() {
        wait.until(ExpectedConditions.urlContains("register"));
        return driver.getCurrentUrl();
    }

    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        driver.findElement(emailField).sendKeys(email);
    }

    public void selectCountry(String option) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(country));
        getDropdown(country).selectByVisibleText(option);
    }

    public String getSelectedCountry() {
        return getDropdown(country).getFirstSelectedOption().getText();
    }

    public void selectState(String option) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(state));
        getDropdown(state).selectByVisibleText(option);
    }

    public String getSelectedState() {
        return getDropdown(state).getFirstSelectedOption().getText();
    }

    public void selectGender(String option) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(gender));
        getDropdown(gender).selectByVisibleText(option);
    }

    public String getSelectedGender() {
        return getDropdown(gender).getFirstSelectedOption().getText();
    }

    public void enterPhoneNumber(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneNumberField));
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        driver.findElement(passwordField).sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField));
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void clickTermsAndConditions() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(termsAndConditions));
        driver.findElement(termsAndConditions).click();
    }

    public void clickSignUpButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(signUpButton));
        driver.findElement(signUpButton).click();
    }

    public String getNameErrorMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameErrorMessage));
        return driver.findElement(nameErrorMessage).getText();
    }

    private Select getDropdown(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return new Select(driver.findElement(locator));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}