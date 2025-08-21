package tests;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.DashboardPage;
import pages.LoginPage;
import utils.Utility;

public class LoginTests {

    public String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    public WebDriver driver;

    @BeforeTest
    public void setup() {
        System.out.println("Before Test executed");
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Open URL
        driver.get(baseUrl);

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @Test(priority = 1, enabled = true)
    public void doLoginWithInvalidCredential() throws InterruptedException {
        LoginPage pg = new LoginPage(driver);

        // Enter invalid username and password
        pg.setUserName("Admin");
        pg.SetPassword("1234");
        pg.clickLoginButton();

        // Validate error message
        String expectedMessage = "Invalid credentials";
        String actualMessage = pg.getInvalidText();

        Assert.assertEquals(actualMessage, expectedMessage);

        Thread.sleep(1500);
    }

    @Test(priority = 2, enabled = true)
    public void loginTestWithValidCredential() {
        LoginPage pg = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        // Enter valid credentials
        pg.setUserName("Admin");
        pg.SetPassword("admin123");
        pg.clickLoginButton();

        // Validate title after successful login
        String pageTitle = dashboardPage.getPageTitle();
        Assert.assertEquals(pageTitle, "OrangeHRM");
    }
    @AfterMethod
    public void Aftermethod(ITestResult result) throws IOException {
        if (ITestResult.FAILURE == result.getStatus()) {
            Utility.TakingScreenshot(driver, result.getName());
        }
    }
    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000); // Optional delay before closing
        if (driver != null) {
            driver.quit();
        }
    }
    }
