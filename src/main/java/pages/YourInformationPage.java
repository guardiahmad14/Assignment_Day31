package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class YourInformationPage extends BasePage {
    public YourInformationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[@id='cancel']")
    private WebElement buttonCancel;

    public void verifyButtonCancelisDisplayed() {
        Assert.assertTrue(buttonCancel.isDisplayed(), "Button Cancel is not displayed");
    }

    @FindBy(id = "first-name")
    private WebElement firstNameTextField;

    @FindBy(id = "last-name")
    private WebElement lastNameTextField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeTextField;

    @FindBy(xpath = "//input[@id='continue']")
    private WebElement continueButton;

    public void verifyFirstNameTextField(){
        Assert.assertTrue(firstNameTextField.isDisplayed(), "First TextField is not displayed");
    }

    public void inputFirstNameTextField(String first){
        firstNameTextField.sendKeys(first);
    }

    public void verifyLastNameTextField(){
        Assert.assertTrue(lastNameTextField.isDisplayed(), "Last Name TextField is not displayed");
    }

    public void inputLastNameTextField(String last){
        lastNameTextField.sendKeys(last);
    }

    public void verifyPostalCodeTextField(){
        Assert.assertTrue(postalCodeTextField.isDisplayed(), "Postal Code TextField is not Displayed");
    }

    public void inputPostalCodeTextField(String postal){
        postalCodeTextField.sendKeys(postal);
    }

    public void verifyContinueButtonIsDisplayed(){
        Assert.assertTrue(continueButton.isDisplayed(), "Continue Button is not displayed");
    }

    public void clickContinueButton(){
        continueButton.click();
    }
}