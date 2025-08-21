package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminPages {

	WebDriver driver;
	WebDriverWait wait;

	public AdminPages(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Admin menu tab
	@FindBy(xpath = "//span[text()='Admin']")
	WebElement adminLink;

	// User Role dropdown
	@FindBy(xpath = "//label[text()='User Role']/ancestor::div[contains(@class,'oxd-grid-item')]//div[contains(@class,'oxd-select-text-input')]")
	WebElement userRoleDropdown;

	// Status dropdown
	@FindBy(xpath = "//label[text()='Status']/ancestor::div[contains(@class,'oxd-grid-item')]//div[contains(@class,'oxd-select-text-input')]")
	WebElement statusDropdown;

	// Reset button
	@FindBy(xpath ="//button[normalize-space()='Reset']")
	WebElement resetButton;

	// Search button
	@FindBy(xpath = "//button[normalize-space()='Search']")
	WebElement searchButton;

	// Message that says records found or not
	@FindBy(xpath = "//span[contains(text(),'Record Found') or contains(text(),'No Records Found')]")
	WebElement recordFoundText;
	@FindBy(xpath = "//div[@class='oxd-table-card']//i[@class='oxd-icon bi-check oxd-checkbox-input-icon']")
	public WebElement firstUserCheckbox;

	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--label-danger orangehrm-button-margin']")
	public WebElement deleteButton;

	@FindBy(xpath = "//button[text()=' Yes, Delete ']")
	public WebElement confirmDeleteButton;

	@FindBy(xpath = "//p[contains(text(),'Successfully Deleted')]")
	public WebElement successToast;
	
	// === Delete User Elements ===
	public void clickAdmin() {
		wait.until(ExpectedConditions.visibilityOf(adminLink)).click();
	}

	public void selectUserRole(String role) {
		wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
		WebElement roleOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[@role='option']/span[text()='" + role + "']")));
		roleOption.click();
	}

	public void selectStatus(String status) {
		wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
		WebElement statusOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[@role='option']/span[text()='" + status + "']")));
		statusOption.click();
	}

	public void clickSearch() {
		wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
	}

	public void clickReset() {
		wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();
	}

	public String getRecordsFoundText() {
		return wait.until(ExpectedConditions.visibilityOf(recordFoundText)).getText();
	}

	public boolean isFilterReset() {
		return userRoleDropdown.getText().contains("Select") &&
				statusDropdown.getText().contains("Select");
	}
	  public void deleteFirstAdminUser() {
	        firstUserCheckbox.click();
	        deleteButton.click();
	        confirmDeleteButton.click();
	    }

	    public boolean isSuccessToastDisplayed() {
	        try {
	            return successToast.isDisplayed();
	        } catch (NoSuchElementException e) {
	            return false;
	        }

	    }}
