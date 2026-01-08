//package tests;
//
//import base.BaseTest;
//import pages.LoginPage;
//import pages.LeavePage;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//public class LeaveTest extends BaseTest {
//
//    @Test
//    public void openLeaveModuleTest() {
//
//        new LoginPage(driver).login("Admin", "admin123");
//
//        LeavePage leavePage = new LeavePage(driver);
//        leavePage.openLeaveModule();
//
////        Assert.assertTrue(
////                ((Object) leavePage).isLeavePageDisplayed(),
////                "Leave page is not displayed");
//    }
//}


// ---------------------------------------------------------



package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.LeavePage;
import org.testng.annotations.Test;

public class LeaveTest extends BaseTest {

    @Test
    public void openLeaveModuleTest() {
        new LoginPage(driver).login("Admin", "admin123");
        new LeavePage(driver).openLeaveModule();
    }
}

