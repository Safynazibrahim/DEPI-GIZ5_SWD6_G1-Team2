package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;
import shared.DemoPopup;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;
    protected CustomerDashboardPage customerDashboardPage;
    protected ProfilePage profilePage;
    protected MyBookingsPage myBookingsPage;
    protected AdminDashboardPage adminDashboardPage;
    protected AdminUsersPage adminUsersPage;

    protected static final String LOGIN_URL = "https://phptravels.net/login";

    @BeforeMethod(alwaysRun = true)
    public void setup(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get(LOGIN_URL);
        DemoPopup.close(driver);
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        driver.quit();
    }


    protected void switchUser(){
        driver.manage().deleteAllCookies();
        driver.get(LOGIN_URL);
        DemoPopup.close(driver);
        loginPage = new LoginPage(driver);
    }
}
