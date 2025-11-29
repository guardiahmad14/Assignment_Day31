package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']")
    private WebElement Addtocartbutton;

    public void clickAddtocartbutton() {
        Addtocartbutton.click();
    }
    
    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement Shoppingcart;
    
    public void clickShoppingcart(){
        Shoppingcart.click();
    }

    @FindBy(xpath = "//div[@class='cart_quantity']")
    private WebElement Quantity;

    public void verifyQuantityisDisplayed(){
        Assert.assertTrue(Quantity.isDisplayed(), "Quantity is not Displayed");
    }

    @FindBy(xpath = "//button[@id='checkout']")
    private WebElement Checkout;

    public void clickCheckout(){
        Checkout.click();
    }
}
