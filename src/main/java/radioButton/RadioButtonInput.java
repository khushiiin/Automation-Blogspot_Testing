package radioButton;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class RadioButtonInput extends BasePage {

	public RadioButtonInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//input[@value = 'male']")
	WebElement selectMale;

	@FindBy(xpath = "//input[@value = 'female']")
	WebElement selectFemale;
	
	public void clickMale() {
		wait.waitForElementToBeClickable(selectMale);
		selectMale.click();
	}
	
	public void clickFemale() {
		wait.waitForElementToBeClickable(selectFemale);
		selectFemale.click();
	}
}
