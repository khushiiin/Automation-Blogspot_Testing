package fileUpload;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class multipleUploadTest extends BaseTest{
	
	multipleUpload file;
	
  @Test
  public void verify_multipleFiles() {
	  file = new multipleUpload(DriverFactory.getDriver());
	  file.chooseFile("C:\\Users\\panka\\Downloads\\TestAutomationPractice Use Cases.pdf");
	  file.chooseFile("C:\\Users\\panka\\Downloads\\Automation Blogspot.xlsx");
	  file.multipleupload();
	  Assert.assertTrue(file.checkStatus().contains("Multiple"));
  }
}
