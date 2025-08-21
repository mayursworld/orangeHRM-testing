package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.PersonalDetailsPage;
import utils.ExcelUtils;


public class PersonalDetailsTest extends BaseTest {

	@DataProvider(name = "personalData")
	public Object[][] getData() {
		return ExcelUtils.readData("", "Sheet1");
	}

	@Test(dataProvider = "personalData")
	public void fillDetails(String fName, String mName, String lName,
			String empID, String otherID, String license,
			String expiry, String dob, String gender) throws InterruptedException {

		PersonalDetailsPage pd = new PersonalDetailsPage(driver);
		pd.login("Admin", "admin123");
		pd.fillPersonalDetails(fName, mName, lName, empID, otherID, license, expiry, dob, gender);
	}
}
