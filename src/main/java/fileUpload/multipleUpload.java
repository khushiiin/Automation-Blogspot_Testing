package fileUpload;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class multipleUpload extends BasePage{

	public multipleUpload(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	@FindBy(id = "multipleFilesInput")
	WebElement multipleFile;
	
	public void chooseFile(String filePath) {
		wait.waitForElementToBeVisible(multipleFile);
		multipleFile.sendKeys(filePath);
	}
	
	@FindBy(xpath = "//button[normalize-space()='Upload Multiple Files']")
	WebElement uploadFile;
	
	public void multipleupload() {
		wait.waitForElementToBeClickable(uploadFile);
		uploadFile.click();
	}
	
	@FindBy(xpath = "//p[@id='multipleFilesStatus']")
	WebElement getFileText;
	
	public String checkStatus() {
		wait.waitForElementToBeVisible(getFileText);
		return getFileText.getText();
	}
	
}
