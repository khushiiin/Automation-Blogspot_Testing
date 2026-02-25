package textBoxes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class TextBoxInput extends BasePage{

	public TextBoxInput(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//input[@placeholder = 'Enter Name']")
	WebElement name;
	
	public void enterName(String n) {
		wait.waitForElementToBeVisible(name);
		name.sendKeys(n);
	}
	
	@FindBy(xpath = "//input[@placeholder = 'Enter EMail']")
	WebElement emailAdd;
	
	public void entermail(String mail) {
		emailAdd.sendKeys(mail);
	}
	
	@FindBy(xpath = "//input[@placeholder = 'Enter Phone']")
	WebElement phoneNum;
	
	public void enterPhone(String num) {
		wait.waitForElementToBeVisible(phoneNum);
		phoneNum.sendKeys(num);
	}
	
	@FindBy(xpath = "//textarea[@id = 'textarea']")
	WebElement address;
	
	public void enterAddress(String add) {
		wait.waitForElementToBeVisible(address);
		address.sendKeys(add);
	}
	
	
	
	
	
	

}
