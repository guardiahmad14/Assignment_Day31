import core.BaseTest;
import core.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import pages.*;

public class OrderTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(OrderTest.class);

    @Test
    public void test001_success_order(){
        log.info("Test Started");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        ProductPage productPage = new ProductPage(DriverManager.getDriver());
        CartPage cartPage = new CartPage(DriverManager.getDriver());
        YourInformationPage yourInformationPage = new YourInformationPage(DriverManager.getDriver());
        OverviewPage overviewPage = new OverviewPage(DriverManager.getDriver());
        CompletedPage completedPage = new CompletedPage(DriverManager.getDriver());

        loginPage.inputUsernameTextField("standard_user");
        loginPage.inputPasswordTextField("secret_sauce");
        loginPage.clickLoginButton();

        productPage.verifySwagLabLogoIsDisplayed();

        cartPage.clickAddtocartbutton();
        cartPage.clickShoppingcart();
        cartPage.verifyQuantityisDisplayed();
        cartPage.clickCheckout();

        yourInformationPage.verifyButtonCancelisDisplayed();

        yourInformationPage.inputFirstNameTextField("Triguardi");
        yourInformationPage.inputLastNameTextField("Ahmad");
        yourInformationPage.inputPostalCodeTextField("872AA");
        yourInformationPage.clickContinueButton();

        overviewPage.verifyTotalPriceisDisplayed();

        overviewPage.clickFinish();

        completedPage.verifyCompletedOrderisDisplayed();

        log.info("Test Finish");
    }
}
