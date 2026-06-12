package uk.gov.hmcts.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import uk.gov.hmcts.framework.core.BasePage;

import java.net.URISyntaxException;
import java.net.URL;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By messageBanner = By.id("message");
    private final By pageTitle = By.cssSelector("h1");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        URL loginPageUrl = getClass().getClassLoader().getResource("app/login.html");
        if (loginPageUrl == null) {
            throw new IllegalStateException("Unable to find app/login.html in src/test/resources");
        }

        try {
            driver.get(loginPageUrl.toURI().toString());
        } catch (URISyntaxException exception) {
            throw new IllegalStateException("Login page resource URI is invalid", exception);
        }
        return this;
    }

    public SecureAreaPage loginSuccessfully(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        submitLogin();
        return new SecureAreaPage(driver);
    }

    public LoginPage attemptLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        submitLogin();
        return this;
    }

    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public LoginPage submitLogin() {
        click(loginButton);
        return this;
    }

    public String getMessage() {
        return textOf(messageBanner);
    }

    public String getTitle() {
        return textOf(pageTitle);
    }
}
