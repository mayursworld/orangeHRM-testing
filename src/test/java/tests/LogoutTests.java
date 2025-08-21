package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.LogoutPage;
import java.time.Duration;

public class LogoutTests extends BaseTest {

    LoginPage loginPage;
    LogoutPage logoutPage;

    @Test(priority = 1)
    public void verifyLogoutFunctionalityAsAdmin() {
        loginPage = new LoginPage(driver);
        logoutPage = new LogoutPage(driver);

        // Admin login
        loginPage.clickLoginButton();

        // Wait until redirected to dashboard
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));

        // Assert login successful
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Login might have failed. Check credentials.");

        // Click profile > logout
        logoutPage.clickUserDropDownButton();
        logoutPage.clickLogoutButton();

        // Wait for login page to load again
        wait.until(ExpectedConditions.urlContains("auth/login"));

        // Assert logout success
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"), "Logout failed.");
    }

   // @Test(priority = 2)
    public void verifyLogoutFunctionalityAsESSUser() {
        loginPage = new LoginPage(driver);
        logoutPage = new LogoutPage(driver);

        // ESS login
       // loginPage.login("ESS", "ess123"); 

        // Wait until redirected to dashboard
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));

        // Assert login successful
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "ESS Login might have failed. Check credentials.");

        // Click profile > logout
        logoutPage.clickUserDropDownButton();
        logoutPage.clickLogoutButton();

        // Wait for login page to load again
        wait.until(ExpectedConditions.urlContains("auth/login"));

        // Assert logout success
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"), "Logout failed for ESS.");
    }
}
