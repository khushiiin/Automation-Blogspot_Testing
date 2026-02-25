package alertHandle;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import alerts.AlertUtil;
import base.BasePage;

public class SimpleALert extends BasePage {

	public SimpleALert(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//button[@id='alertBtn']")
	WebElement simpleAlert;

	public void clickSimpleAlert() {
		wait.waitForElementToBeVisible(simpleAlert);
		simpleAlert.click();
	    AlertUtil.acceptAlert();
	}
}
