package tests;

import base.BaseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario1_simpleFormTest extends BaseTest {

	@Test
	public void validateSimpleFormMessage() throws InterruptedException {

		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
		w.until(ExpectedConditions.elementToBeClickable(By.linkText("Simple Form Demo"))).click();
//driver.findElement(By.linkText("Simple Form Demo")).click();

		Assert.assertTrue(driver.getCurrentUrl().contains("simple-form-demo"), "URL does not contain simple-form-demo");

		String message = "Welcome to TestMu AI";
		Thread.sleep(2000);
		driver.findElement(By.id("user-message")).sendKeys(message);
		driver.findElement(By.id("showInput")).click();

		String displayedText = driver.findElement(By.id("message")).getText();

		Assert.assertEquals(displayedText, message, "Displayed message does not match input");
	}
}