package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MyBookingsPage extends LoggedInBasePage {

    By pageTitleBy = By.cssSelector(".bk-sum-head h1");

    String expectedPageTitle = "My Bookings";

    public MyBookingsPage(WebDriver driver){
        super(driver);
    }

    public String getPageTitle(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitleBy)).getText();
    }

    public String getExpectedPageTitle(){
        return expectedPageTitle;
    }
}