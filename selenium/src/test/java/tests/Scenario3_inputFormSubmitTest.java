package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario3_inputFormSubmitTest extends BaseTest {

	@Test
	public void validateInputFormSubmission() {

		driver.findElement(By.linkText("Input Form Submit")).click();

		driver.findElement(By.xpath("//button[text()='Submit']")).click();

		String validationMessage = driver.findElement(By.name("name")).getAttribute("validationMessage");

		Assert.assertEquals(validationMessage, "Please fill out this field.");

		driver.findElement(By.name("name")).sendKeys("Shubham Kale");
		driver.findElement(By.name("email")).sendKeys("test@email.com");
		driver.findElement(By.name("password")).sendKeys("Password@123");
		driver.findElement(By.name("company")).sendKeys("Test Company");
		driver.findElement(By.name("website")).sendKeys("https://example.com");

		Select country = new Select(driver.findElement(By.name("country")));
		country.selectByVisibleText("United States");

		driver.findElement(By.name("city")).sendKeys("New York");
		driver.findElement(By.name("address_line1")).sendKeys("Street 1");
		driver.findElement(By.name("address_line2")).sendKeys("Street 2");
		driver.findElement(By.name("state")).sendKeys("NY");
		driver.findElement(By.name("zip")).sendKeys("10001");

		driver.findElement(By.xpath("//button[text()='Submit']")).click();

		String successMessage = driver.findElement(By.className("success-msg")).getText();

		Assert.assertTrue(successMessage.contains("Thanks for contacting us"), "Success message not displayed");
	}
}
