package checkBox;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class CheckBoxInput extends BasePage{

	public CheckBoxInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//input[@value = 'sunday']")
	WebElement sunday;
	
	@FindBy(xpath = "//input[@value = 'monday']")
	WebElement monday;
	
	@FindBy(xpath = "//input[@value = 'tuesday']")
	WebElement tuesday;
	
	@FindBy(xpath = "//input[@value = 'wednesday']")
	WebElement wednesday;
	
	@FindBy(xpath = "//input[@value = 'thursday']")
	WebElement thursday;
	
	@FindBy(xpath = "//input[@value = 'friday']")
	WebElement friday;
	
	@FindBy(xpath = "//input[@value = 'saturday']")
	WebElement saturday;
	
	public void selectSunday() {
		wait.waitForElementToBeClickable(sunday);
		sunday.click();
	}
	
	public void selectMonday() {
		wait.waitForElementToBeClickable(monday);
		monday.click();
	}
	
	public void clickTuesday() {
		wait.waitForElementToBeClickable(tuesday);
		tuesday.click();
	}
	
	public void clickWednesday() {
		wait.waitForElementToBeClickable(wednesday);
		wednesday.click();
	}
	
	public void clickThursday() {
		wait.waitForElementToBeClickable(thursday);
		thursday.click();
	}
	
	public void clickFriday() {
		wait.waitForElementToBeClickable(friday);
		friday.click();
	}
	
	public void clickSaturday() {
		wait.waitForElementToBeClickable(saturday);
		saturday.click();
	}
	

}
