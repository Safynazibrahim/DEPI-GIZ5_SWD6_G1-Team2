package tests;

import base.BaseTest;
import data.TestData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AdminE2ETests extends BaseTest {
    @Test(groups = "positive")
    public void adminLogin_findsCustomerInUsers(){
        adminDashboardPage = loginPage.loginAsAdmin(TestData.ADMIN_EMAIL, TestData.ADMIN_PASSWORD);
        Assert.assertTrue(adminDashboardPage.getWelcomeMessage()
                        .contains(adminDashboardPage.getExpectedWelcomeMessage()),
                "Admin welcome message is not shown");
        Assert.assertTrue(adminDashboardPage.getUserRole()
                        .equalsIgnoreCase(adminDashboardPage.getExpectedRole()),
                "Role is not admin");
        adminUsersPage = adminDashboardPage.navigateToUsersPage();
        adminUsersPage.searchUser(TestData.CUSTOMER_EMAIL);
        Assert.assertEquals(adminUsersPage.getNumberOfRows(), 1,
                "Search did not return exactly one user");
        Assert.assertEquals(adminUsersPage.getFirstRowEmail(), TestData.CUSTOMER_EMAIL,
                "The result is not the demo customer");
        Assert.assertTrue(adminUsersPage.getFirstRowRole()
                        .equalsIgnoreCase(adminUsersPage.getExpectedCustomerRole()),
                "The demo customer's role is not customer");
    }

    @Test(groups = "negative")
    public void adminLogin_wrongPassword(){
        loginPage.loginBy(TestData.ADMIN_EMAIL, "wrongpass123");
        Assert.assertTrue(loginPage.getActualErrorMessage().contains(loginPage.getExpectedErrorMessage()),
                "'Invalid Credentials' message is not shown");
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "left the login page with a wrong password");
        driver.get(TestData.ADMIN_DASHBOARD_URL);
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Admin dashboard opened without login");
    }

    @DataProvider(name = "searchVariants")
    public Object[][] searchVariants(){
        return new Object[][]{
                {"USER@PHPTRAVELS.COM"},
                {"  user@phptravels.com  "},
                {"user@phptravels"},
        };
    }

    @Test(groups = "edge", dataProvider = "searchVariants")
    public void adminUsersSearch_unusualInput_findsCustomer(String searchText){
        adminDashboardPage = loginPage.loginAsAdmin(TestData.ADMIN_EMAIL, TestData.ADMIN_PASSWORD);
        Assert.assertTrue(adminDashboardPage.getWelcomeMessage()
                        .contains(adminDashboardPage.getExpectedWelcomeMessage()),
                "Admin is not logged in");
        adminUsersPage = adminDashboardPage.navigateToUsersPage();
        adminUsersPage.searchUser(searchText);
        Assert.assertEquals(adminUsersPage.getNumberOfRows(), 1,
                "Search '" + searchText + "' did not return exactly one user");
        Assert.assertEquals(adminUsersPage.getFirstRowEmail(), TestData.CUSTOMER_EMAIL,
                "Search '" + searchText + "' did not find the demo customer");
    }
}