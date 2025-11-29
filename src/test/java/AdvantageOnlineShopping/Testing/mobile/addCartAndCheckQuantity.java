package AdvantageOnlineShopping.Testing.mobile;

import org.testng.annotations.Test;

public class addCartAndCheckQuantity extends AppTest {

    @Test
    public void testAddCartAndCheckQuantity() {
        openApp();
        login();                          
        addProductToCartAndCheckQuantity();
    }
}
