package tests;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.SignUpPage;

public class SignUpTest {

    WebDriver driver;
    SignUpPage signUpPage;

    // Runs before all tests
    @BeforeClass
    public void setUp() {

        // Automatically downloads correct ChromeDriver version
        WebDriverManager.chromedriver().setup();

        // Launch Chrome browser
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Open TikTok SignUp page
        driver.get("https://www.tiktok.com/login");

        // Initialize Page Object
        signUpPage = new SignUpPage(driver);

    }

    @Test
    public void testSignUp() {
        // Click on "Sign Up" button
        signUpPage.openSignUp();

        // Select "Use phone or email" option
        signUpPage.chooseEmailOption();

        // Enter email (dummy for testing)
        signUpPage.enterEmail("testemail1234@gmail.com");

        // Enter password
        signUpPage.enterPassword("StrongPass123!");

        // Click Next (TikTok will show CAPTCHA or OTP after this)
        signUpPage.clickNext();

        System.out.println("Automation completed until verification page.");
    }

    // Cleanup after running test
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
