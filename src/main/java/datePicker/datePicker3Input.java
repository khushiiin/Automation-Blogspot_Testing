package datePicker;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class datePicker3Input extends BasePage {

	public datePicker3Input(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "start-date")
	WebElement startDate;
	
	public void enterStartDate(String d) {
		wait.waitForElementToBeVisible(startDate);
		startDate.sendKeys(d);
	}
	
	@FindBy(id = "end-date")
	WebElement endDate;
	
	public void enterEndDate(String d) {
		wait.waitForElementToBeVisible(endDate);
		endDate.sendKeys(d);
	}
	
	@FindBy(xpath = "//button[@class = 'submit-btn']")
	WebElement submitDate;
	
	public void clickSubmit() {
		wait.waitForElementToBeClickable(submitDate);
		submitDate.click();
	}

}
