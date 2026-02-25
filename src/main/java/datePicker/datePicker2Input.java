package datePicker;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class datePicker2Input extends BasePage {

	public datePicker2Input(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "txtDate")
	WebElement date;
	
	@FindBy(className = "ui-datepicker-month")
	WebElement monthName;
	
	@FindBy(className = "ui-datepicker-year")
	WebElement yearSelect;
	
	@FindBy(xpath = "//a[text()='2']")
	WebElement dateSelect;
	
	public void enterDate() {
		// Click date field
		date.click();

		// Select Month
		Select month = new Select(monthName);
		month.selectByVisibleText("Sep");

		// Select Year
		Select year = new Select(yearSelect);
		year.selectByVisibleText("2016");

		// Select Date
		dateSelect.click();
	}

}
