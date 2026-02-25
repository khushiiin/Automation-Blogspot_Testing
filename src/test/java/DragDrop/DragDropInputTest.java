package DragDrop;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class DragDropInputTest extends BaseTest {
	
	DragDropInput drag;

  @Test
  public void verify_DragDrop() {
	  drag = new DragDropInput(DriverFactory.getDriver());
	  drag.dragDropEvent();
  }
}
