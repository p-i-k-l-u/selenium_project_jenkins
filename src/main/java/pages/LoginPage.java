//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import utils.WaitUtils;
//
//public class LoginPage {
//
//    private WebDriver driver;
//
//    private By username = By.name("username");
//    private By password = By.name("password");
//    private By loginBtn = By.xpath("//button[@type='submit']");
//
//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public void login(String user, String pass) {
//        WaitUtils.waitForElement(driver, username);
//        driver.findElement(username).sendKeys(user);
//        driver.findElement(password).sendKeys(pass);
//        driver.findElement(loginBtn).click();
//    }
//}

//-------------------------------------------------------------


package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        WaitUtils.waitForElement(driver, username);
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}

