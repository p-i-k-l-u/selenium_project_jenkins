package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.PIMPage;
import org.testng.annotations.Test;

public class PIMTest extends BaseTest {

    @Test
    public void openPIMModuleTest() {

        new LoginPage(driver).login("Admin", "admin123");

        PIMPage pimPage = new PIMPage(driver);
        pimPage.openPIMModule();
        pimPage.clickAddEmployee();
        
        
    }
}
