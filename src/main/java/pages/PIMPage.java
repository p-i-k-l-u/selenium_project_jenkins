package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class PIMPage {

    private WebDriver driver;

    private By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    private By addEmployeeBtn =
            By.xpath("//button[normalize-space()='Add']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPIMModule() {
        WaitUtils.waitForElement(driver, pimMenu);
        driver.findElement(pimMenu).click();
    }

    public void clickAddEmployee() {
        WaitUtils.waitForElement(driver, addEmployeeBtn);
        driver.findElement(addEmployeeBtn).click();
    }
}
