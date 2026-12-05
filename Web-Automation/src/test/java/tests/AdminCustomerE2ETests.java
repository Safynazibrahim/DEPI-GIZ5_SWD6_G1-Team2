package tests;

import base.BaseTest;
import data.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * One journey, two roles: what the customer sees about their own account
 * must be what the admin sees about that customer.
 */
public class AdminCustomerE2ETests extends BaseTest {

    @Test(groups = "positive")
    public void customerAccount_isVisibleToAdmin(){
        customerDashboardPage =
                loginPage.loginAsCustomer(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
        Assert.assertTrue(customerDashboardPage.getLoggedInUserName()
                        .contains(customerDashboardPage.getExpectedUserName()),
                "Customer is not logged in");
        profilePage = customerDashboardPage.navigateToProfilePage();
        String customerEmail = profilePage.getEmail();
        loginPage = profilePage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Customer was not logged out");
        adminDashboardPage = loginPage.loginAsAdmin(TestData.ADMIN_EMAIL, TestData.ADMIN_PASSWORD);
        Assert.assertTrue(adminDashboardPage.getWelcomeMessage()
                        .contains(adminDashboardPage.getExpectedWelcomeMessage()),
                "Admin is not logged in");
        adminUsersPage = adminDashboardPage.navigateToUsersPage();
        adminUsersPage.searchUser(customerEmail);
        Assert.assertEquals(adminUsersPage.getNumberOfRows(), 1,
                "Search did not return exactly one user");
        Assert.assertEquals(adminUsersPage.getFirstRowEmail(), customerEmail,
                "Admin cannot find the customer's account");
        Assert.assertTrue(adminUsersPage.getFirstRowRole()
                        .contains(adminUsersPage.getExpectedCustomerRole()),
                "Admin does not see the role customer for this account");
    }
}