package datePicker;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class datePicker2InputTest extends BaseTest {
	
	datePicker2Input datePicker;
	
  @Test
  public void date2Select() {
	  datePicker = new datePicker2Input(DriverFactory.getDriver());
	  datePicker.enterDate();
  }
}
