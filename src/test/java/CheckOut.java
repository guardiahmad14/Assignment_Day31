import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckOut {

    @Test
    public void checkout_order_success() { //test_tri adalah nama function
        System.setProperty("webdriver.gecko.diver", System.getProperty("user.dir")+"/driver/geckodriver.exe");
        WebDriver driver = new FirefoxDriver(); //sesuaikan dengan browser yang dipakai

        driver.get("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@id='login-button']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        WebElement product = driver.findElement(By.xpath("//div[normalize-space()='Sauce Labs Backpack']"));
        Assert.assertTrue(product.isDisplayed(), "Halaman Tidak Ditemukan");

        driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        WebElement cart = driver.findElement(By.xpath("//div[@class='cart_quantity']"));
        Assert.assertTrue(cart.isDisplayed(), "Ini Bukan Halaman Cart");

        driver.findElement(By.xpath("//button[@id='checkout']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        WebElement checkout = driver.findElement(By.xpath("//button[@id='cancel']"));
        Assert.assertTrue(checkout.isDisplayed(), "Ini Bukan Halaman Information");

        driver.findElement(By.id("first-name")).sendKeys("Triguardi");
        driver.findElement(By.id("last-name")).sendKeys("Ahmad");
        driver.findElement(By.id("postal-code")).sendKeys("123456");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.findElement(By.xpath("//input[@id='continue']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        WebElement overview = driver.findElement(By.xpath("//div[normalize-space()='Price Total']"));
        Assert.assertTrue(overview.isDisplayed(), "Anda Belum di Halaman Checkout");

        driver.findElement(By.xpath("//button[@id='finish']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement finish = driver.findElement(By.xpath("//h2[@class='complete-header']"));
        Assert.assertTrue(finish.isDisplayed(),"Belum Selesai");

        driver.quit();
    }
}
