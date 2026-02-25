package dropDown;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class ColorDropDownInput extends BasePage{

	public ColorDropDownInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "colors")
	WebElement colorDrop;

	public void selectColor(String color) {
	    wait.waitForElementToBeVisible(colorDrop);
	    Select select = new Select(colorDrop);
	    select.selectByVisibleText(color);
	}
	
}
