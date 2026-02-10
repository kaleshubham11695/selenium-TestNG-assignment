package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import utils.WaitUtil;

public class TestScenario1 extends BaseTest {

@Test(timeOut = 20000)
public void validatePageTitle() {

WaitUtil.waitForPageLoad(driver);

SoftAssert softAssert = new SoftAssert();

String actualTitle = driver.getTitle();
System.out.println("Title = = "+actualTitle);
softAssert.assertEquals(actualTitle, "Incorrect Title");

System.out.println("Execution continued after SoftAssert");

softAssert.assertAll();
}
}