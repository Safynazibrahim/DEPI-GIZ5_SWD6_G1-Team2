package tests;

import base.BaseTest;
import data.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminDashboardPage;

public class CustomerE2ETests extends BaseTest {
    // edge
    @Test(groups = "edge")
    public void customerLogin_emailWithSpaces(){
        customerDashboardPage =
                loginPage.loginAsCustomer(" " + TestData.CUSTOMER_EMAIL + " ", TestData.CUSTOMER_PASSWORD);
        Assert.assertTrue(customerDashboardPage.getLoggedInUserName().contains("Demo User"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"));
    }

    // positive
    @Test(groups = "positive")
    public void customerLogin_viewProfileAndBookings(){
        customerDashboardPage =
                loginPage.loginAsCustomer(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
        Assert.assertTrue(customerDashboardPage.getLoggedInUserName()
                        .contains(customerDashboardPage.getExpectedUserName()),
                "Customer name is not shown in the header");
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"),
                "User did not in the customer dashboard");
        Assert.assertTrue(customerDashboardPage.getUserRole()
                        .contains(customerDashboardPage.getExpectedRole()),
                "Role is not customer");
        profilePage = customerDashboardPage.navigateToProfilePage();
        Assert.assertEquals(profilePage.getEmail(), TestData.CUSTOMER_EMAIL,
                "Profile email is not the login email");
        myBookingsPage = profilePage.navigateToMyBookingsPage();
        Assert.assertEquals(myBookingsPage.getPageTitle(), myBookingsPage.getExpectedPageTitle(),
                "Bookings page did not open");
        loginPage = myBookingsPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Not on the login page after logout");
        Assert.assertTrue(loginPage.getLogoutMessage().contains(loginPage.getExpectedLogoutMessage()),
                "Logout success message is not shown");
    }
    @Test(groups = "negative")
    public void customer_cannotOpenAdminPages(){
        customerDashboardPage =
                loginPage.loginAsCustomer(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
        Assert.assertTrue(customerDashboardPage.getLoggedInUserName()
                        .contains(customerDashboardPage.getExpectedUserName()),
                "Customer is not logged in");
        driver.get(TestData.ADMIN_DASHBOARD_URL);
        Assert.assertTrue(customerDashboardPage.getLoggedInUserName()
                        .contains(customerDashboardPage.getExpectedUserName()),
                "User is no longer the customer");
        adminDashboardPage = new AdminDashboardPage(driver);
        Assert.assertFalse(adminDashboardPage.isWelcomeMessageDisplayed(),
                "Customer can see the admin dashboard");
        Assert.assertFalse(driver.getCurrentUrl().contains("/admin"),
                "Customer stayed on an admin URL");
        loginPage = customerDashboardPage.logout();
        driver.get(TestData.CUSTOMER_DASHBOARD_URL);
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Logged-out user can still open the customer dashboard");
    }
}