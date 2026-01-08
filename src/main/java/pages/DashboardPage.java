//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import utils.WaitUtils;
//
//public class DashboardPage {
//
//    private WebDriver driver;
//
//    private By dashboardHeader =
//            By.xpath("//h6[normalize-space()='Dashboard']");
//    
//
//    public DashboardPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public boolean isDashboardDisplayed() {
//        WaitUtils.waitForElement(driver, dashboardHeader);
//        return driver.findElement(dashboardHeader).isDisplayed();
//    }
//}


// -----------------------------------------------------------


package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class DashboardPage {

    WebDriver driver;
    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardDisplayed() {
        WaitUtils.waitForElement(driver, dashboardHeader);
        return driver.findElement(dashboardHeader).isDisplayed();
    }
}
