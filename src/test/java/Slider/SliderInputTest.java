package Slider;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class SliderInputTest extends BaseTest {
	SliderInput slider;
  
  @Test
  public void veridy_leftSlider() {
	  slider = new SliderInput(DriverFactory.getDriver());
	  slider.moveLeftHandle(30);
  }
  
  @Test
  public void veridy_rightSlider() {
	  slider = new SliderInput(DriverFactory.getDriver());
	  slider.moveRightHandle(-30);
  }
}
