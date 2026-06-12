package uk.gov.hmcts.framework.tests;

import org.testng.annotations.Test;
import uk.gov.hmcts.framework.core.BaseTest;
import uk.gov.hmcts.framework.pages.LoginPage;
import uk.gov.hmcts.framework.pages.SecureAreaPage;
import uk.gov.hmcts.framework.testdata.LoginTestData;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTests extends BaseTest {

    @Test(description = "Positive scenario: registered user can log in with valid credentials")
    public void userCanLoginWithValidCredentials() {
        log.info("Opening login page and submitting valid credentials");

        SecureAreaPage secureAreaPage = new LoginPage(driver)
                .open()
                .loginSuccessfully(LoginTestData.validUsername(), LoginTestData.validPassword());

        assertEquals(
                secureAreaPage.getSuccessMessage(),
                "You logged into a secure area!",
                "Success message should be displayed after successful login"
        );
        assertTrue(secureAreaPage.isLogoutButtonDisplayed(), "Logout button should be visible after login");
    }

    @Test(
            dataProvider = "invalidLoginData",
            dataProviderClass = LoginTestData.class,
            description = "Negative scenarios: user receives helpful validation errors for invalid login attempts"
    )
    public void userCannotLoginWithInvalidCredentials(String username, String password, String expectedMessage) {
        log.info("Opening login page and submitting invalid credentials for username: {}", username);

        LoginPage loginPage = new LoginPage(driver)
                .open()
                .attemptLogin(username, password);

        assertEquals(
                loginPage.getMessage(),
                expectedMessage,
                "A meaningful validation message should be shown"
        );
        assertEquals(loginPage.getTitle(), "Sign in", "User should remain on login page after failed login");
    }
}
