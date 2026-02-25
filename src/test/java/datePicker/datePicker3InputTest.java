package datePicker;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class datePicker3InputTest extends BaseTest {
	
	datePicker3Input datePicker;
  @Test
  public void verify_DatePicker3() {
	  
	  datePicker = new datePicker3Input(DriverFactory.getDriver());
	  datePicker.enterStartDate("02-11-2003");
	  datePicker.enterEndDate("24-02-2026");
	  datePicker.clickSubmit();
  }
}
