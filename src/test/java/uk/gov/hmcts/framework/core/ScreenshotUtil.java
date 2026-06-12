package uk.gov.hmcts.framework.core;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {
    private ScreenshotUtil() {
    }

    public static String capture(WebDriver driver, String screenshotName) {
        if (!(driver instanceof TakesScreenshot)) {
            return "Screenshot not supported by this driver";
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String safeName = screenshotName.replaceAll("[^a-zA-Z0-9-_]", "_");
        Path screenshotDirectory = Path.of("screenshots");
        Path destination = screenshotDirectory.resolve(safeName + "-" + timestamp + ".png");

        try {
            Files.createDirectories(screenshotDirectory);
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination);
            return destination.toAbsolutePath().toString();
        } catch (IOException exception) {
            return "Unable to capture screenshot: " + exception.getMessage();
        }
    }
}
