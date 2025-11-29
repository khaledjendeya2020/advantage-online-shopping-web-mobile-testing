package AdvantageOnlineShopping.Testing.mobile;

import org.testng.annotations.Test;

public class testLogout extends AppTest {

    @Test
    public void testLogoutFlow() {
        openApp();
        login();
        logout();
    }
}
