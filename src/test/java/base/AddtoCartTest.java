package base;

import org.testng.annotations.Test;

import pages.CartPage;

public class AddtoCartTest extends BaseTest {

    @Test
    public void onlineShopping() throws InterruptedException {

        CartPage cp = new CartPage(driver);

        cp.checkout(
                "Abhaya",
                "Thilak",
                "abhayathilak@gmail.com",
                "Padinhare Kuyyalil House",
                "Kannur",
                "670672",
                "US",
                "123456789",
                "Abhaya Thilak",
                "12/30",
                "256");

        Thread.sleep(3000);

        System.out.println(driver.getCurrentUrl());
    }
}