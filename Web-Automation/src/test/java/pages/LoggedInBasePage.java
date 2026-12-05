package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import shared.DemoPopup;

import java.time.Duration;
import java.util.List;

public class LoggedInBasePage {
    WebDriver driver;
    WebDriverWait wait;


    By userMenuButtonBy     = By.xpath("//button[contains(@class,'hd-chip is-round')]/span[2]");   // name in the header button ("Demo User" / "Super Admin")
    By userRoleBy           = By.cssSelector(".hd-menu-user .hd-menu-meta");          // "customer" / "admin"
    By profileMenuItemBy    = By.cssSelector("a.hd-menu-item[href$='/profile']");
    By myBookingsMenuItemBy = By.cssSelector("a.hd-menu-item[href$='/bookings']");
    By logoutMenuItemBy     = By.cssSelector("a.hd-menu-item[href$='/logout']");

    public LoggedInBasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getLoggedInUserName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuButtonBy)).getText();
    }

    public void openUserMenu(){
        List<WebElement> logoutItems = driver.findElements(logoutMenuItemBy);
        boolean menuIsOpen = !logoutItems.isEmpty() && logoutItems.get(0).isDisplayed();

        if (!menuIsOpen){
            WebElement userButton = wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuButtonBy));
            new Actions(driver).moveToElement(userButton).perform();
            wait.until(ExpectedConditions.visibilityOfElementLocated(logoutMenuItemBy));
        }
    }

    public String getUserRole(){
        openUserMenu();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userRoleBy)).getText();
    }

    public ProfilePage navigateToProfilePage(){
        openUserMenu();
        wait.until(ExpectedConditions.elementToBeClickable(profileMenuItemBy)).click();
        return new ProfilePage(driver);
    }

    public MyBookingsPage navigateToMyBookingsPage(){
        openUserMenu();
        wait.until(ExpectedConditions.elementToBeClickable(myBookingsMenuItemBy)).click();
        return new MyBookingsPage(driver);
    }

    public LoginPage logout(){
        openUserMenu();
        wait.until(ExpectedConditions.elementToBeClickable(logoutMenuItemBy)).click();
        DemoPopup.close(driver);
        return new LoginPage(driver);
    }
}