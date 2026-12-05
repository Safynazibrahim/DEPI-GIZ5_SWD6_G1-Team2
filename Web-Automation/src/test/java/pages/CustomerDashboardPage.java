package pages;

import org.openqa.selenium.WebDriver;

public class CustomerDashboardPage extends LoggedInBasePage{

    String expectedUserName = "Demo User";
    String expectedRole     = "CUSTOMER";

    public CustomerDashboardPage(WebDriver driver){
        super(driver);
    }

    public String getExpectedUserName(){
        return expectedUserName;
    }

    public String getExpectedRole(){
        return expectedRole;
    }
}
