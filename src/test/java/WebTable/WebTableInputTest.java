package WebTable;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;

public class WebTableInputTest extends BaseTest {

    WebTableInput table;

    @BeforeMethod
    public void setupTable() {
        table = new WebTableInput(driver);
    }

    @Test
    public void verify_WebTableHeader() {
        Assert.assertEquals(table.getHeaderCount(), 4);
        Assert.assertEquals(table.getHeaderText(0), "BookName");
        Assert.assertEquals(table.getHeaderText(1), "Author");
        Assert.assertEquals(table.getHeaderText(2), "Subject");
        Assert.assertEquals(table.getHeaderText(3), "Price");
    }

    @Test
    public void verify_webTableRow() {
        Assert.assertEquals(table.getRowCount(), 6);
    }

    @Test
    public void verify_webTableCol() {
        Assert.assertEquals(table.getColumnCount(), 4);
    }

    @Test
    public void verify_CellDataWebTable() {
        Assert.assertEquals(table.getCellData(1, 1), "Learn Selenium");
        Assert.assertEquals(table.getCellData(1, 4), "300");
    }
}