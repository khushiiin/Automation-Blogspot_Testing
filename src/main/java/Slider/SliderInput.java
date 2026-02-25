package Slider;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class SliderInput extends BasePage{

	public SliderInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
		 @FindBy(xpath = "//div[@id='HTML7']//span[1]") // Example button
		  WebElement leftHandle;

		 @FindBy(xpath = "//div[@id='HTML7']//span[1]") // Example button
		    WebElement rightHandle;
		 
		 public void moveLeftHandle(int xOffset) {
			 	wait.waitForElementToBeClickable(leftHandle);
		        Actions actions = new Actions(driver);
		        actions.clickAndHold(leftHandle).moveByOffset(xOffset, 0).release().build().perform();
		    }

		    // Move right handle by offset
		    public void moveRightHandle(int xOffset) {
		    		wait.waitForElementToBeClickable(rightHandle);
		        Actions actions = new Actions(driver);
		        actions.clickAndHold(rightHandle).moveByOffset(xOffset, 0).release().build().perform();
		    	}
}
