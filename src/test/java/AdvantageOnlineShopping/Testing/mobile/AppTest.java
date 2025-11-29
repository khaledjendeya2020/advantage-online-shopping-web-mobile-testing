package AdvantageOnlineShopping.Testing.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;

import static org.testng.Assert.assertEquals;

public class AppTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("deviceName", "emulator-5554");
        capabilities.setCapability("platformVersion", "16");
        capabilities.setCapability("automationName", "UiAutomator2");
        capabilities.setCapability("appPackage", "com.Advantage.aShopping");
        capabilities.setCapability("appActivity", "com.Advantage.aShopping.SplashActivity");
        capabilities.setCapability("noReset", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

   //  shared steps 

    protected void openApp() {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.Advantage.aShopping:id/imageViewMenu")));
        System.out.println("Advantage Shopping app launched successfully!");
    }

    protected void login() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.Advantage.aShopping:id/imageViewMenu"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.LinearLayout[@content-desc='Login']/android.widget.LinearLayout")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.LinearLayout[@content-desc='Login']/android.widget.LinearLayout")))
                .click();

        WebElement userNameField = (WebElement) driver.findElementByAndroidUIAutomator(
                "new UiSelector().text(\"USER NAME\")"
        );
        userNameField.click();
        userNameField.clear();
        userNameField.sendKeys("khaledjendeyh");

        String password = "Khaled123@";
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.TextView[@text='PASSWORD']")))
                .sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.Button[@content-desc='Login']")))
                .click();
    }

    protected String addProductToCartAndCheckQuantity() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.TextView[@resource-id='com.Advantage.aShopping:id/textViewCategory' and @text='LAPTOPS']")))
                .click();

        String productQuantity = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.TextView[@resource-id='com.Advantage.aShopping:id/textViewProductQuantity']")))
                .getText();
        System.out.println("Product Quantity on product page: " + productQuantity);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//android.widget.ImageView[@resource-id='com.Advantage.aShopping:id/imageViewProduct'])[1]")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.Button[@content-desc='ADD TO CART']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.ImageView[@resource-id='com.Advantage.aShopping:id/imageViewCart']")))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.TextView[@resource-id='com.Advantage.aShopping:id/textViewCartQuantity']")));

        String cartQuantity = driver.findElement(
                By.xpath("//android.widget.TextView[@resource-id='com.Advantage.aShopping:id/textViewCartQuantity']"))
                .getText();

        System.out.println("Product Quantity in Cart: " + cartQuantity);

        assertEquals(cartQuantity, productQuantity);

        return cartQuantity;
    }

    protected void checkout() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.ImageView[@content-desc='Cart access']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.Button[@content-desc='checkoutButton']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.Button[@content-desc='PAY NOW']")))
                .click();

        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.TextView[@text='Your cart was successfully purchased']")));

        String displayedText = successMessage.getText();
        System.out.println("Displayed Message: " + displayedText);
        assertEquals(displayedText, "Your cart was successfully purchased");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.ImageView[@resource-id='com.Advantage.aShopping:id/imageViewCloseDialog']")))
                .click();
    }

    protected void logout() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.ImageView[@content-desc='Main Menu']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//android.widget.TextView[@resource-id='com.Advantage.aShopping:id/textViewMenuSignOut']")))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.Button[@resource-id='android:id/button2']")));

        driver.findElement(
                By.xpath("//android.widget.Button[@resource-id='android:id/button2']"))
                .click();
    }
}
