//package tests;
//
//import base.BaseTest;
//import pages.LoginPage;
//import pages.DashboardPage;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//public class LoginTest extends BaseTest {
//
//    @Test
//    public void validLoginTest() {
//
//        LoginPage loginPage = new LoginPage(driver);
//        loginPage.login("Admin", "admin123");
//
//        DashboardPage dashboard = new DashboardPage(driver);
//        Assert.assertTrue(
//                dashboard.isDashboardDisplayed(),
//                "Dashboard not displayed after login");
//    }
//}


// ------------------------------------------------------------

package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard not displayed after successful login"
        );
    }
}
