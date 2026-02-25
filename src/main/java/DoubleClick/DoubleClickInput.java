package DoubleClick;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class DoubleClickInput extends BasePage{

	public DoubleClickInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id='field1']")
	WebElement field1;
	
	public String getFieldText1() {
	    wait.waitForElementToBeVisible(field1);
	    return field1.getAttribute("value");
	}
	
	@FindBy(xpath = "//input[@id='field2']")
	WebElement field2;
	
	public void getFieldText2(String text) {
		wait.waitForElementToBeVisible(field2);
		 field2.sendKeys(text);
	}
	
	@FindBy(xpath = "//button[normalize-space()='Copy Text']")
	WebElement doubleclickBtn;
	
	public void performDoubleClk() {
		Actions myaction = new Actions(driver);
		myaction.doubleClick(doubleclickBtn).perform();
	}
}
