package dropDown;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class CountryDropDownInput extends BasePage{

	public CountryDropDownInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "country")
	WebElement country;
	
	public void selectCountry() {
		wait.waitForElementToBeClickable(country);
		country.click();
	}
	
	public void selectOne(String countryName) {
		Select select = new Select (country);
		select.selectByVisibleText(countryName);
		
	}

}
