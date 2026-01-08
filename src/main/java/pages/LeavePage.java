//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//public class LeavePage {
//
//    WebDriver driver;
//
//    By leaveMenu = By.xpath("//span[text()='Leave']");
//
//    public LeavePage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public void openLeaveModule() {
//        driver.findElement(leaveMenu).click();
//    }
//}

// -----------------------------------------------------

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LeavePage {

    WebDriver driver;

    By leaveMenu = By.xpath("//span[text()='Leave']");

    public LeavePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLeaveModule() {
        WaitUtils.waitForElement(driver, leaveMenu);
        driver.findElement(leaveMenu).click();
    }
}
