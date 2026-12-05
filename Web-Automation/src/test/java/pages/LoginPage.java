package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    By emailBy = By.id("email");
    By passwordBy = By.id("password");
    By loginButtonBy = By.xpath("//button[@class='btn w-full']");
    By actualErrorMessageBy = By.xpath("//div[contains(@class,'alert-error')]//p[1]");
    String expectedErrorMessage = "Invalid Credentials";
    By logoutMessageBy      = By.cssSelector(".alert-success p");
    String expectedLogoutMessage = "You have been logged out successfully";

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }
    public void setEmail(String email){
        WebElement emailField = driver.findElement(emailBy);
        emailField.sendKeys(email);
    }

    public void setPassword(String password){
        WebElement passwordField = driver.findElement(passwordBy);
        passwordField.sendKeys(password);
    }

    public void clickLoginButton(){
        WebElement loginButton = driver.findElement(loginButtonBy);
        loginButton.click();
    }

    public String getActualErrorMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(actualErrorMessageBy)).getText();
    }

    public String getExpectedErrorMessage(){
        return expectedErrorMessage;
    }

    public String getLogoutMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutMessageBy)).getText();
    }

    public String getExpectedLogoutMessage(){
        return expectedLogoutMessage;
    }

    public void loginBy(String email, String password){
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }
    public CustomerDashboardPage loginAsCustomer(String email, String password){
        loginBy(email,password);
        return new CustomerDashboardPage(driver);
    }

    public AdminDashboardPage loginAsAdmin(String email, String password){
        loginBy(email,password);
        return new AdminDashboardPage(driver);
    }

}
