package radioButton;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class RadioButtonInputTest extends BaseTest {
	
	RadioButtonInput radio;
	
  @Test
  public void verify_clickMale() {
	  radio = new RadioButtonInput(DriverFactory.getDriver());
	  radio.clickMale();
  }
  
  @Test
  public void verify_clickFemale() {
	  radio = new RadioButtonInput(DriverFactory.getDriver());
	  radio.clickFemale();
  }
}
