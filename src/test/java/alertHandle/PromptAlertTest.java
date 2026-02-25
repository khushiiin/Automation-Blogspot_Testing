package alertHandle;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class PromptAlertTest extends BaseTest {
	PromptAlert alert;
  @Test
  public void verify_prompt() {
	  
	  alert = new PromptAlert(DriverFactory.getDriver());
	  String name = "Khushi Nema";
	  alert.enterPrompt(name );
	  Assert.assertEquals(alert.getAlertMsg(), "Hello " + name + "! How are you today?");
	  
  }
}
