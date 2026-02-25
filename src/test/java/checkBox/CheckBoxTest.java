package checkBox;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class CheckBoxTest extends BaseTest{
	CheckBoxInput checkbox;
	
  @Test(priority = 1)
  public void select_Days() {
	  checkbox = new CheckBoxInput(DriverFactory.getDriver());
	  checkbox.selectSunday();
	  checkbox.selectMonday();
	  checkbox.clickTuesday();
	  checkbox.clickWednesday();
	  checkbox.clickThursday();
	  checkbox.clickFriday();
	  checkbox.clickSaturday();
  }
  
  
  @Test(priority = 2)
  public void deselect_Days() {
	  checkbox = new CheckBoxInput(DriverFactory.getDriver());
	  checkbox.selectSunday();
	  checkbox.selectMonday();
	  checkbox.clickTuesday();
	  checkbox.clickWednesday();
	  checkbox.clickThursday();
	  checkbox.clickFriday();
	  checkbox.clickSaturday();
  }
  
  @Test(priority = 3)
  public void select_SundayMonday() {
	  checkbox = new CheckBoxInput(DriverFactory.getDriver());
	  checkbox.selectSunday();
	  checkbox.selectMonday();
  }
  
  @Test(priority = 4)
  public void deselect_Monday() {
	  checkbox = new CheckBoxInput(DriverFactory.getDriver());
	  checkbox.selectMonday();
  }
}
