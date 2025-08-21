package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class PersonalDetailsPage {
    WebDriver driver;

    public PersonalDetailsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Login
    @FindBy(name = "username") WebElement username;
    @FindBy(name = "password") WebElement password;
    @FindBy(css = "button[type='submit']") WebElement loginBtn;

    // Menu
    @FindBy(xpath = "//span[text()='My Info']") WebElement myInfo;

    // Personal Info Fields
    @FindBy(name = "firstName") WebElement firstName;
    @FindBy(name = "middleName") WebElement middleName;
    @FindBy(name = "lastName") WebElement lastName;

    @FindBy(xpath = "//label[text()='Employee Id']/following::input[1]") WebElement empId;
    @FindBy(xpath = "//label[text()='Other Id']/following::input[1]") WebElement otherId;
    @FindBy(xpath = "//label[text()=\"Driver's License Number\"]/following::input[1]") WebElement licenseNo;
    @FindBy(xpath = "//label[text()='License Expiry Date']/following::input[1]") WebElement licenseExpiry;

    @FindBy(xpath = "//label[text()='Nationality']/following::div[contains(@class,'oxd-select-text')]") WebElement nationality;
    @FindBy(xpath = "//label[text()='Marital Status']/following::div[contains(@class,'oxd-select-text')]") WebElement maritalStatus;

    @FindBy(xpath = "//label[text()='Date of Birth']/following::input[1]") WebElement dob;

    @FindBy(xpath = "//label[text()='Gender']/following::input[@value='1']") WebElement genderMale;
    @FindBy(xpath = "//label[text()='Gender']/following::input[@value='2']") WebElement genderFemale;

    @FindBy(xpath = "//button[normalize-space()='Save']") WebElement saveBtn;

    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }

    public void fillPersonalDetails(String fName, String mName, String lName, String empID,
                                     String otherID, String license, String expiry, String dobInput, String gender) throws InterruptedException {
        myInfo.click();
        Thread.sleep(2000);

        firstName.clear();
        firstName.sendKeys(fName);

        middleName.clear();
        middleName.sendKeys(mName);

        lastName.clear();
        lastName.sendKeys(lName);

        empId.clear();
        empId.sendKeys(empID);

        otherId.clear();
        otherId.sendKeys(otherID);

        licenseNo.clear();
        licenseNo.sendKeys(license);

        licenseExpiry.clear();
        licenseExpiry.sendKeys(expiry);

        dob.clear();
        dob.sendKeys(dobInput);

        if (gender.equalsIgnoreCase("male")) {
            genderMale.click();
        } else {
            genderFemale.click();
        }

        saveBtn.click();
    }
}
