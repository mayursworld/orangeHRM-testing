package tests;

import base.BaseTest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.PIMPages;
import utils.Utility;

public class PIMTests extends BaseTest {

	PIMPages pimPages;

	@BeforeMethod
	public void setUpTest() {
		super.setUp();
		pimPages = new PIMPages(driver);
		login(AdminAccount, AdminPassword); 
	}

	@Test(priority = 1, description = "Verify employee can be added successfully in PIM")
	public void addEmployeeTest() {
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");

		pimPages.goToAddEmployeePage();
		pimPages.fillEmployeeForm("mayur", "v", "khan");
		pimPages.clickSave();

		// Assertion 
		String message = pimPages.getSuccessMessage();
		Assert.assertTrue(message.contains("Success"), "Expected success message after adding employee, but got: " + message);
	}
	@AfterMethod
	public void Aftermethod(ITestResult result) throws IOException {
		if (ITestResult.FAILURE == result.getStatus()) {
			Utility.TakingScreenshot(driver, result.getName());
		}
	}
}