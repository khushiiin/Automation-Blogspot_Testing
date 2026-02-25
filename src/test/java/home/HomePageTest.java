package home;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class HomePageTest extends BaseTest{
	
	HomePage home = new HomePage(DriverFactory.getDriver());
	
  @Test
  public void verify_Title() {
	  home = new HomePage(DriverFactory.getDriver());
	  System.out.println(driver.getTitle());
	  String actualTitle = home.title();
	  String expectedTitle = "Automation Testing Practice";

	  Assert.assertEquals(actualTitle, expectedTitle, 
	          "Title does not match!");
  }
  
  @Test
  public void verify_Heading() {
	  home = new HomePage(DriverFactory.getDriver());
	  Assert.assertTrue(home.headDisplay());
  }
  
  @Test
  public void verify_PageUrl() {
	  home = new HomePage(DriverFactory.getDriver());
	  System.out.println(driver.getCurrentUrl());
	  Assert.assertEquals(home.getUrl(), "https://testautomationpractice.blogspot.com/");
  }
}
