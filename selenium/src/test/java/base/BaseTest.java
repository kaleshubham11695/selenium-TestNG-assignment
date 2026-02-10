package base;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

protected WebDriver driver;

//@Parameters({"browser", "platform", "url"})
@BeforeMethod
public void setUp() throws Exception {

//driver = new ChromeDriver();

driver = new ChromeDriver();


driver.manage().window().maximize();
driver.get("https://www.testmuai.com/selenium-playground/");
}

@AfterMethod
public void tearDown() {
if (driver != null) {
driver.quit();
}
}
}
