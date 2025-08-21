package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPages {
	
	WebDriver driver;
	WebDriverWait wait;

	public PIMPages(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	  // Sidebar -> PIM
    @FindBy(xpath = "//span[text()='PIM']")
    WebElement pimTab;

    // Add Employee Button
    @FindBy(xpath = "//a[normalize-space()='Add Employee']")
    WebElement addEmployeeButton;

    // Employee Details Fields
    @FindBy(name = "firstName")
    WebElement firstNameInput;

    @FindBy(name = "middleName")
    WebElement middleNameInput;

    @FindBy(name = "lastName")
    WebElement lastNameInput;

    // Save Button
    @FindBy(xpath = "//button[normalize-space()='Save']")
    WebElement saveButton;

    // Success Toast Message (after Save)
    By toastMessage = By.xpath("//div[@id='oxd-toaster_1']//p[contains(@class,'oxd-text--toast-message')]");

    // Actions
    public void goToAddEmployeePage() {
        wait.until(ExpectedConditions.elementToBeClickable(pimTab)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeButton)).click();
    }

    public void fillEmployeeForm(String firstName, String middleName, String lastName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput)).sendKeys(firstName);
        middleNameInput.sendKeys(middleName);
        lastNameInput.sendKeys(lastName);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public String getSuccessMessage() {
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));
        return toast.getText();
    }
}
