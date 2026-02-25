package DragDrop;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class DragDropInput extends BasePage{

	public DragDropInput(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "draggable")
	WebElement dragBox;
	
	@FindBy(id = "droppable")
	WebElement dropBox;
	
	public void dragDropEvent() {
		Actions myaction = new Actions(driver);
		myaction.dragAndDrop(dragBox, dropBox).build().perform();
	}

}
