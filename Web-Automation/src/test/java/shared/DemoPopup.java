package shared;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * The "I Understand & Continue" demo popup appears again after every logout,
 * so both BaseTest AND the pages need to close it.
 * A static method in its own class can be called from anywhere: DemoPopUp.close(driver);
 */
public class DemoPopup {

    public static void close(WebDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("acknowledgeDemoWarning"))).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("demoWarningModal")));
        } catch (TimeoutException e) {
            // popup did not appear within 5 seconds: nothing to close
        }
    }
}