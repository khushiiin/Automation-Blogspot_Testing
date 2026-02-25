package MouseHover;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class mouseHoverPointTest extends BaseTest{
	
	mouseHoverPoint mouse;
	
  @Test
  public void verify_MouseHover() throws InterruptedException {
	  
	  mouse = new mouseHoverPoint(DriverFactory.getDriver());
	  
	  mouse.clickMouseHover();
	  

  }
}
