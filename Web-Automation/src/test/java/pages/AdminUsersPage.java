package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdminUsersPage extends LoggedInBasePage {

    By searchInputBy   = By.name("q");
    By searchButtonBy  = By.cssSelector("button.cr-btn[aria-label='Search']");
    By userRowsBy      = By.cssSelector("tr.row-item");
    By firstRowEmailBy = By.cssSelector("tr.row-item td[data-column='email']");
    By firstRowRoleBy  = By.cssSelector("tr.row-item td[data-column='role']");

    String expectedCustomerRole = "Customer";

    public AdminUsersPage(WebDriver driver){
        super(driver);
    }
    public void searchUser(String text){
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputBy));
        search.clear();
        search.sendKeys(text);
        wait.until(ExpectedConditions.elementToBeClickable(searchButtonBy)).click();
        wait.until(ExpectedConditions.urlContains("q="));
    }
    public int getNumberOfRows(){
        return driver.findElements(userRowsBy).size();
    }
    public String getFirstRowEmail(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstRowEmailBy)).getText();
    }
    public String getFirstRowRole(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstRowRoleBy)).getText();
    }
    public String getExpectedCustomerRole(){
        return expectedCustomerRole;
    }
}