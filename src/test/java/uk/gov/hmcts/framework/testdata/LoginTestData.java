package uk.gov.hmcts.framework.testdata;

import org.testng.annotations.DataProvider;
import uk.gov.hmcts.framework.core.ConfigReader;

public final class LoginTestData {
    private LoginTestData() {
    }

    public static String validUsername() {
        return ConfigReader.get("validUsername", "admin@example.com");
    }

    public static String validPassword() {
        return ConfigReader.get("validPassword", "Password123!");
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return new Object[][]{
                {"wrong-user@example.com", validPassword(), "Your username is invalid!"},
                {validUsername(), "WrongPassword123!", "Your password is invalid!"},
                {"", validPassword(), "Username is required"},
                {validUsername(), "", "Password is required"}
        };
    }
}
