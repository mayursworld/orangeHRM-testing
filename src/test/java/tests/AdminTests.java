package tests;

import base.BaseTest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPages;
import utils.Utility;

public class AdminTests extends BaseTest {

    AdminPages adminPages;

    @BeforeMethod
    public void setUp() {
        super.setUp(); 
        adminPages = new AdminPages(driver);
        login(AdminAccount, AdminPassword); // 

        
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers");
    }

    @Test(priority = 1, description = "Filter users by role and status")
    public void filterUsersByRoleAndStatus() {
        adminPages.selectUserRole("Admin");
        adminPages.selectStatus("Enabled");
        adminPages.clickSearch();

        String recordFoundText = adminPages.getRecordsFoundText();
        Assert.assertTrue(recordFoundText.contains("Record Found"), "Filtered results are not correct.");
    }

    @Test(priority = 2, description = "Reset the user filters")
    public void resetUserFilter() {
        adminPages.clickReset();
        Assert.assertTrue(adminPages.isFilterReset(), "Filters were not reset correctly.");
    }

    @Test(priority = 3, description = "Delete first Admin user") 
    public void deleteAdminUserTest() {
        adminPages.selectUserRole("Admin");
        adminPages.selectStatus("Enabled");
        adminPages.clickSearch();
        adminPages.deleteFirstAdminUser();
        Assert.assertTrue(adminPages.isSuccessToastDisplayed(), "Success toast not displayed after deletion.");
    }
    @AfterMethod
    public void Aftermethod(ITestResult result) throws IOException {
        if (ITestResult.FAILURE == result.getStatus()) {
            Utility.TakingScreenshot(driver, result.getName());
        }
    }
}
