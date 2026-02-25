package home;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//h1[@class = 'title']")
	WebElement headWebsite;
	
	public boolean headDisplay() {
		wait.waitForElementToBeVisible(headWebsite);
		return headWebsite.isDisplayed();
	}
	
	public String title() {
		return driver.getTitle();
	}
	
	public String getUrl() {
		return driver.getCurrentUrl();
	}
	
	

}
