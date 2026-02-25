package datePicker;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class datePicker1InputTest extends BaseTest {
	datePicker1Input datePicker;
  @Test
  public void date1Select() {
	  datePicker = new datePicker1Input(DriverFactory.getDriver());
	  datePicker.enterDate("02/11/2003");
  }
}
