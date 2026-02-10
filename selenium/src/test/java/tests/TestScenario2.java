package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class TestScenario2 extends BaseTest {

@Test(timeOut = 20000)
public void checkboxValidation() {
WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
driver.findElement(By.linkText("Checkbox Demo")).click();

By checkbox = By.xpath("(//input[@type=\"checkbox\"])[1]");

w.until(ExpectedConditions.presenceOfElementLocated(checkbox));
w.until(ExpectedConditions.elementToBeClickable(checkbox)).click();

//driver.findElement(checkbox).click();
Assert.assertTrue(w.until(ExpectedConditions.elementToBeSelected(checkbox)),"CheckBox is selected");

//driver.findElement(checkbox).click();
w.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
Assert.assertFalse(driver.findElement(checkbox).isSelected(),"CheckBox is Unselected");
}
}
