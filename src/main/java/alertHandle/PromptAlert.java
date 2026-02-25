package alertHandle;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import alerts.AlertUtil;
import base.BasePage;

public class PromptAlert extends BasePage {

	public PromptAlert(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "promptBtn")
	WebElement promptAlert;
	
	@FindBy(xpath = "//p[@id = 'demo']")
	WebElement alertMsg;

	
	public void enterPrompt(String s) {
		wait.waitForElementToBeVisible(promptAlert);
		promptAlert.click();
		Alert myalert = driver.switchTo().alert();
		myalert.sendKeys(s);
		myalert.accept();
	}
	
	public String getAlertMsg() {
		wait.waitForElementToBeVisible(alertMsg);
		return alertMsg.getText();
	}
	

}
