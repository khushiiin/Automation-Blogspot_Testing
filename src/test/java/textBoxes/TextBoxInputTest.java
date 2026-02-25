package textBoxes;

import java.util.Random;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.RandomUtils;

public class TextBoxInputTest extends BaseTest{
	
	TextBoxInput input;
	
  @Test
  public void verify_NameTextBox() {
	  input = new TextBoxInput(DriverFactory.getDriver());
	  input.enterName(RandomUtils.randomFullName());
  }
  
  @Test
  public void verify_emailTextBox() {
	  input = new TextBoxInput(DriverFactory.getDriver());
	  input.entermail(RandomUtils.randomEmail());
  }
  
  @Test
  public void verify_PhoneNumberTextBox() {
	  input = new TextBoxInput(DriverFactory.getDriver());
	  input.enterPhone(RandomUtils.randomPhoneNumber());
  }
  
  @Test
  public void verify_AddressTextBox() {
	  input = new TextBoxInput(DriverFactory.getDriver());
	  input.enterAddress(RandomUtils.randomAddress());
  }
}
