package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class OverviewPage extends BasePage {
    public OverviewPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//div[@class='summary_total_label']")
    private WebElement priceTotal;

    public void verifyTotalPriceisDisplayed(){
        Assert.assertTrue(priceTotal.isDisplayed(), "Total Price is Not Displayed");
    }

    @FindBy(xpath = "//button[@id='finish']")
    private WebElement Finish;

    public void clickFinish(){
        Finish.click();
    }
}
