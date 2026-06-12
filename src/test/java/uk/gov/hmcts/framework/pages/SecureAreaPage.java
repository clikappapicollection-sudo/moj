package uk.gov.hmcts.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import uk.gov.hmcts.framework.core.BasePage;

public class SecureAreaPage extends BasePage {
    private final By successMessage = By.id("secure-message");
    private final By logoutButton = By.id("logout-button");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessage() {
        return textOf(successMessage);
    }

    public boolean isLogoutButtonDisplayed() {
        return visible(logoutButton).isDisplayed();
    }

    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver);
    }
}
