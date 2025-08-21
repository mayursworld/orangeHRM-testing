package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private final By userDropDownButton = By.xpath("//span[@class='oxd-userdropdown-tab']");

    private final By logoutButton = By.xpath("//a[text()='Logout']");

    // Constructor
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void clickUserDropDownButton() {
        WebElement dropDown = wait.until(ExpectedConditions.elementToBeClickable(userDropDownButton));
        dropDown.click();
    }

    public void clickLogoutButton() {
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        logoutBtn.click();
    }
}
