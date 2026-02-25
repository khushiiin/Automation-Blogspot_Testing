package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import config.ConfigReader;
@Listeners(reports.ExtentManager.class)
public class BaseTest {
	protected WebDriver driver;

//	@BeforeSuite
	
	@BeforeMethod
	public void setup() {
		System.setProperty("webdriver.chrome.silentOutput", "true");
		java.util.logging.Logger.getLogger("org.openqa.selenium").setLevel(java.util.logging.Level.OFF);
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		DriverFactory.getDriver().get(ConfigReader.get("url"));
	}

//	@AfterSuite
	
	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}