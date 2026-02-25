package WebTable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class WebTableInput extends BasePage {

    public WebTableInput(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//table[@name='BookTable']//th")
    List<WebElement> headers;

    @FindBy(xpath = "//table[@name='BookTable']/tbody/tr")
    List<WebElement> rows;

    @FindBy(xpath = "//table[@name='BookTable']//th")
    List<WebElement> columns;
    // ===== Methods =====

    public int getHeaderCount() {
    	wait.waitForElementToBeVisible(headers);
        return headers.size();
    }

    public int getRowCount() {
    	wait.waitForElementToBeVisible(rows);
    	System.out.print(rows.size());
        return rows.size() - 1; 
    }

    public int getColumnCount() {
    	wait.waitForElementToBeVisible(columns);
        return columns.size();
    }

    public String getHeaderText(int index) {
    	wait.waitForElementToBeVisible(headers);
        return headers.get(index).getText();
    }

    public String getCellData(int row, int col) {
        int actualRow = row + 1; // skip header
        String xpath = "//table[@name='BookTable']//tbody//tr[" 
                        + actualRow + "]/td[" + col + "]";
        return driver.findElement(By.xpath(xpath)).getText();
    }
}