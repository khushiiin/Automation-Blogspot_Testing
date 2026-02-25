package fileUpload;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class singleFile extends BasePage {

	public singleFile(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "singleFileInput")
	WebElement singleFile;
	
	public void chooseFile(String filePath) {
		wait.waitForElementToBeVisible(singleFile);
		singleFile.sendKeys(filePath);
	}
	
	@FindBy(xpath = "//button[normalize-space()='Upload Single File']")
	WebElement uploadFile;
	
	public void singleupload() {
		wait.waitForElementToBeClickable(uploadFile);
		uploadFile.click();
	}
	
	@FindBy(xpath = "//p[@id='singleFileStatus']")
	WebElement getFileText;
	
	public String checkStatus() {
		wait.waitForElementToBeVisible(getFileText);
		return getFileText.getText();
	}
	
	

}
