package MouseHover;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class mouseHoverPoint extends BasePage{

	public mouseHoverPoint(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(className = "dropbtn")
	WebElement mouseHoverBtn;
	
	public void clickMouseHover() {
		wait.waitForElementToBeClickable(mouseHoverBtn);
		Actions myaction = new Actions(driver);
		myaction.moveToElement(mouseHoverBtn).build().perform();
	}

	
}
