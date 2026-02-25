package alertHandle;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import alerts.AlertUtil;
import base.BasePage;

public class ConfirmationAlert extends BasePage{
	
	public ConfirmationAlert(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//button[@id='confirmBtn']")
	WebElement confirmAlert;
	
	@FindBy(xpath = "//p[@id = 'demo']")
	WebElement alertMsg;

	public void acceptAlert() {
		wait.waitForElementToBeVisible(confirmAlert);
		confirmAlert.click();
	    AlertUtil.acceptAlert();
	}
	
	public void dismissAlert() {
		wait.waitForElementToBeVisible(confirmAlert);
		confirmAlert.click();
	    AlertUtil.dismissAlert();
	}
	
	public String getAlertMsg() {
		wait.waitForElementToBeVisible(alertMsg);
		return alertMsg.getText();
	}
}
