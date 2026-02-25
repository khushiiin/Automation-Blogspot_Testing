package dropDown;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class AnimalDropDownTest extends BaseTest{
	
	AnimalDropDown animal;
	
  @Test
  public void selectAnimal() {
	  animal = new AnimalDropDown(DriverFactory.getDriver());
	  animal.selectAnimal("Cat");
  }
}
