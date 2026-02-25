package dropDown;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import dropDown.CountryDropDownInput;

public class CountryDropDownTest extends BaseTest{
	
	CountryDropDownInput country;
	
  @Test
  public void selectIndia() {
	  country = new CountryDropDownInput(DriverFactory.getDriver());
	  country.selectCountry();
	  country.selectOne("India");
  }
}
