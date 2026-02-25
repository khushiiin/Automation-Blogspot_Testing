package datePicker;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class datePicker1Input extends BasePage {

	public datePicker1Input(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "datepicker")
	WebElement date;
	
	public void enterDate(String d) {
		wait.waitForElementToBeVisible(date);
		date.sendKeys(d);
	}

}
