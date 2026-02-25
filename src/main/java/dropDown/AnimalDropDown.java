package dropDown;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class AnimalDropDown extends BasePage{

	public AnimalDropDown(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "animals")
	WebElement animalsDrop;

	public void selectAnimal(String animal) {
	    wait.waitForElementToBeVisible(animalsDrop);
	    Select select = new Select(animalsDrop);
	    select.selectByVisibleText(animal);
	}
}
