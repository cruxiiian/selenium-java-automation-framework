package tests;

import base.BaseTest;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.TestDataReader;

/**
 * Login regression suite: one positive case, one locked-out case,
 * and a data-driven negative-login case that runs the SAME test method
 * against multiple rows of bad credentials pulled from testdata.json.
 */
public class LoginTest extends BaseTest {

    @Test(description = "Standard user should log in successfully and reach the inventory page")
    public void validLoginShouldReachInventoryPage() {
        LoginPage loginPage = new LoginPage(driver);
        String username = TestDataReader.getField("validLogin", "username");
        String password = TestDataReader.getField("validLogin", "password");

        InventoryPage inventoryPage = loginPage.loginAs(username, password);

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page did not load after valid login");
    }

    @Test(description = "Locked out user should see an error and stay on login page")
    public void lockedOutUserShouldSeeError() {
        LoginPage loginPage = new LoginPage(driver);
        String username = TestDataReader.getField("lockedOutLogin", "username");
        String password = TestDataReader.getField("lockedOutLogin", "password");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected error message for locked out user");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Error message did not mention locked out user");
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        JsonNode invalidLogins = TestDataReader.get("invalidLogins");
        Object[][] data = new Object[invalidLogins.size()][3];
        for (int i = 0; i < invalidLogins.size(); i++) {
            JsonNode row = invalidLogins.get(i);
            data[i][0] = row.get("username").asText();
            data[i][1] = row.get("password").asText();
            data[i][2] = row.get("expectedError").asText();
        }
        return data;
    }

    @Test(dataProvider = "invalidLoginData",
          description = "Data-driven negative login: same test logic run across multiple bad credential sets")
    public void invalidLoginShouldShowExpectedError(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected an error message but none was shown");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError),
                "Error message did not match expected text for username='" + username + "'");
    }
}
