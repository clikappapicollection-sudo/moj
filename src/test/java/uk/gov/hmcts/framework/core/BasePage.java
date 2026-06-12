package uk.gov.hmcts.framework.core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        int waitSeconds = ConfigReader.getInt("explicitWaitSeconds", 10);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(text == null ? "" : text);
    }

    protected void click(By locator) {
        clickable(locator).click();
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }
}
