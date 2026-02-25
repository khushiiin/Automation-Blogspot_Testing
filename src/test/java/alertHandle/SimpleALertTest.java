package alertHandle;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class SimpleALertTest extends BaseTest {
	
	SimpleALert alert;
	
  @Test
  public void verify_simpleAlert() {
	  
	  alert = new SimpleALert(DriverFactory.getDriver());
	  alert.clickSimpleAlert();
  }
}
