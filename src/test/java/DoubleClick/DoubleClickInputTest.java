package DoubleClick;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class DoubleClickInputTest extends BaseTest {
	
	DoubleClickInput dblclk;
  @Test
  public void verify_doubleClick() {
	  
	  dblclk = new DoubleClickInput(DriverFactory.getDriver());
	 String text =  dblclk.getFieldText1();
	 System.out.println(text);
	 dblclk.getFieldText2(text);
	 dblclk.performDoubleClk();
  }
}
