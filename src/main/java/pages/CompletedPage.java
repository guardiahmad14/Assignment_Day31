package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class CompletedPage extends BasePage {
    public CompletedPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h2[@class='complete-header']")
    private WebElement completedOrder;

    public void verifyCompletedOrderisDisplayed(){
        Assert.assertTrue(completedOrder.isDisplayed(), "Completed Order is Displayed as a Header");
    }
}
