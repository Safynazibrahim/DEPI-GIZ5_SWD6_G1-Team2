package pages;

import data.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
public class AdminDashboardPage extends LoggedInBasePage {

    By welcomeMessageBy = By.xpath("//*[contains(text(),'Welcome Back')]");
    String expectedWelcomeMessage = "Welcome Back, Super Admin";
    String expectedUserName       = "Super Admin";
    String expectedRole           = "admin";

    public AdminDashboardPage(WebDriver driver){
        super(driver);
    }

    public String getWelcomeMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessageBy)).getText();
    }

    public boolean isWelcomeMessageDisplayed(){
        List<WebElement> messages = driver.findElements(welcomeMessageBy);
        return !messages.isEmpty() && messages.get(0).isDisplayed();
    }

    public AdminUsersPage navigateToUsersPage(){
        driver.get(TestData.ADMIN_USERS_URL);
        return new AdminUsersPage(driver);
    }

    public String getExpectedWelcomeMessage(){
        return expectedWelcomeMessage;
    }

    public String getExpectedUserName(){
        return expectedUserName;
    }

    public String getExpectedRole(){
        return expectedRole;
    }
}