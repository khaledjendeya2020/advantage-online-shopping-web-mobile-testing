package AdvantageOnlineShopping.Testing.mobile;

import org.testng.annotations.Test;

public class Login extends AppTest {

    @Test
    public void testLogin() {
        openApp();
        login();
    }
}
