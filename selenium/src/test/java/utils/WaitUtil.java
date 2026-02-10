package utils;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {

public static void waitForPageLoad(WebDriver driver) {

new WebDriverWait(driver, Duration.ofSeconds(20))
.until(webDriver ->
((JavascriptExecutor) webDriver)
.executeScript("return document.readyState")
.equals("complete"));
}
}