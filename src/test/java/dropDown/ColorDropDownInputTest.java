package dropDown;
 
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class ColorDropDownInputTest extends BaseTest{
	
	ColorDropDownInput color;
	
  @Test
  public void clickColor() {
	  color = new ColorDropDownInput(DriverFactory.getDriver());
	  	color.selectColor("Red");
  }
}
