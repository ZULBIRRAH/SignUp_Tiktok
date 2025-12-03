package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignUpPage {

    WebDriver driver;
    WebDriverWait wait;

    // TikTok "Sign up" (bottom button)
    By signUpBtn = By.xpath("//span[@data-e2e='bottom-sign-up']");

    // Phone/email option
    @FindBy(xpath = "//div[contains(text(),'Use phone or email')]")
    WebElement phoneEmailOption;

    // Email input field
    @FindBy(name = "email")
    WebElement emailField;

    // Password input field
    @FindBy(name = "password")
    WebElement passwordField;

    // Next button
    @FindBy(xpath = "//button[contains(text(),'Next')]")
    WebElement nextButton;

    // Constructor
    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // IMPORTANT: must initialize @FindBy elements
        PageFactory.initElements(driver, this);
    }

    // Click the main sign-up button
    public void openSignUp() {
        WebElement signUp = wait.until(
                ExpectedConditions.elementToBeClickable(signUpBtn)
        );
        signUp.click();
    }

    // Select phone/email option
    public void chooseEmailOption() {
        wait.until(ExpectedConditions.elementToBeClickable(phoneEmailOption)).click();
    }

    // Enter email
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(email);
    }

    // Enter password
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(password);
    }

    // Click next
    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }
}
