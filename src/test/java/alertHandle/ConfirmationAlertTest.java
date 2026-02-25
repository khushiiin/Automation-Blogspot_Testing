package alertHandle;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class ConfirmationAlertTest extends BaseTest {
	
	ConfirmationAlert alert;
	
  @Test
  public void verify_ConfirmAccept() {
	  
	  alert = new ConfirmationAlert(DriverFactory.getDriver());
	  alert.acceptAlert();
	  Assert.assertEquals(alert.getAlertMsg(), "You pressed OK!");
  }
  
  @Test
  public void verify_ConfirmDismiss() {
	  
	  alert = new ConfirmationAlert(DriverFactory.getDriver());
	  alert.dismissAlert();
	  Assert.assertEquals(alert.getAlertMsg(), "You pressed Cancel!");
  }
}
