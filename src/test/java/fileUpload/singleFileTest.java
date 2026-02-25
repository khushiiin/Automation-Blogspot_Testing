package fileUpload;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class singleFileTest extends BaseTest {
	
	singleFile file;
  @Test
  public void verify_singleupload() {
	  file = new singleFile(DriverFactory.getDriver());
	  file.chooseFile("C:\\Users\\panka\\Downloads\\TestAutomationPractice Use Cases.pdf");
	  file.singleupload();
	  Assert.assertTrue(file.checkStatus().contains("Single"));
  }
}
