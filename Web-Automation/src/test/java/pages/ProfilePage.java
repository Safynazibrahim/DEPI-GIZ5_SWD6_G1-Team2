package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends LoggedInBasePage {

    By emailFieldBy = By.id("email");

    public ProfilePage(WebDriver driver){
        super(driver);
    }

    public String getEmail(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldBy)).getDomProperty("value");
    }
}