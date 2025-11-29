package web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class BaseWebTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeTest
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        // 2) هنا نجهز الـ WebDriverWait
        wait = new WebDriverWait(driver, 20);

        driver.get("https://www.advantageonlineshopping.com/#/");
    }

    @Test(priority = 1)
    public void openAdvantageSite() {
        WebElement speakersCategory = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(.,'SPEAKERS') and contains(.,'Shop Now')]")
                )
        );
        assertTrue(speakersCategory.isDisplayed());
        System.out.println("Advantage Online Shopping web site opened successfully");
    }

    @Test(priority = 2)
    public void testLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("menuUser"))).click();

        WebElement userNameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password")));

        userNameField.clear();
        userNameField.sendKeys("khaledjendeyh");

        passwordField.clear();
        passwordField.sendKeys("Khaled123@");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("sign_in_btn"))).click();

    }

    @Test(priority = 3)
    public void addCartAndCheckQuantity() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("speakersImg"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.className("imgProduct"))).click();


        WebElement quantityField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("quantity")));
        String productQty = quantityField.getAttribute("value");
        System.out.println("Quantity on product page = " + productQty);

        wait.until(ExpectedConditions.elementToBeClickable(By.name("save_to_cart"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.id("menuCart"))).click();

//        WebElement cartQtyElement = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//lable[@class='ng-binding']")));
//        String cartQty = cartQtyElement.getAttribute("value");
//        System.out.println("Quantity in cart = " + cartQty);
//
//        assertEquals(cartQty, productQty);
    }

    @Test(priority = 4)
    public void testCheckout() {
        // زرار Check Out
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='checkOutPopUp']"))).click();

        // Next
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@id='next_btn']"))).click();

        // اختيار SafePay (radio button)
        //wait.until(ExpectedConditions.elementToBeClickable(
       //         By.xpath("//input[@name='safepay']"))).click();

        // حقول SafePay Username / Password
        WebElement safeUser = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@name='safepay_username']")));
        WebElement safePass = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@name='safepay_password']")));

        safeUser.clear();
        safeUser.sendKeys("KhaledJendeyh");
        safePass.clear();
        safePass.sendKeys("Khaled123@");

        // زرار Pay Now
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@id='pay_now_btn_SAFEPAY']"))).click();

        // رسالة النجاح
        WebElement successMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'roboto-regular') and contains(@class,'ng-scope')]")));

        String text = successMsg.getText();
        System.out.println("Displayed message = " + text);

        assertTrue(text.contains("Thank you for buying with Advantage"));
    }

    @Test(priority = 5)
    public void testLogout() {
        // فتح قائمة اليوزر (اللي فوق)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='menuUser']"))).click();

        // كليك على Sign out أو الـ option اللي عندها الكلاس ده
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@class='option ng-scope']"))).click();
    }}
