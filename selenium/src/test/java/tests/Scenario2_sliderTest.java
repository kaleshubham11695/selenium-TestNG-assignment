package tests;

import base.BaseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario2_sliderTest extends BaseTest {

	@Test
	public void moveSliderTo95() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Drag & Drop Sliders"))).click();

		By sliderLocator = By.xpath("//input[@type='range' and @value='15']");
		By valueLocator = By.id("rangeSuccess");

		WebElement slider = wait.until(ExpectedConditions.elementToBeClickable(sliderLocator));

// Focus slider
		slider.click();

// Move slider using keyboard 
		for (int i = 0; i < 80; i++) {
			Thread.sleep(1000);
			slider.sendKeys(Keys.ARROW_RIGHT);
		}

		String finalValue = wait.until(ExpectedConditions.visibilityOfElementLocated(valueLocator)).getText();

		Assert.assertEquals(finalValue, "95", "Slider value did not reach 95");
	}
}