package AdvantageOnlineShopping.Testing.mobile;

import org.testng.annotations.Test;

public class testCheckout extends AppTest {

    @Test
    public void testCheckoutFlow() {
        openApp();
        login();
        addProductToCartAndCheckQuantity();   // prepares the cart
        checkout();
    }
}
