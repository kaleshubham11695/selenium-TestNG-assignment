package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class TestScenario3 extends BaseTest {

@Test(timeOut = 20000)
public void validateAlert() throws InterruptedException 
{
	WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	w.until(ExpectedConditions.elementToBeClickable(By.linkText("Javascript Alerts"))).click();

By alertBtn = By.xpath("//button[text()='Click Me']");
Thread.sleep(2000);

w.until(ExpectedConditions.elementToBeClickable(alertBtn)).click();

Alert alert = w.until(ExpectedConditions.alertIsPresent());
String alrtTxt = alert.getText();

Assert.assertEquals(alrtTxt, "I am an alert box!");

alert.accept();
}
}