package tests;

import java.util.*;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.*;

public class AmazonTest extends BaseTest {

    @Test
    public void completeFlow() throws InterruptedException {

        LoginPage login = new LoginPage(driver); 
        login.login("your_email", "your_password"); //pass your email and password

        Thread.sleep(3000);

        HomePage home = new HomePage(driver);
        home.searchProduct("Mobile");

        Thread.sleep(9000);

        Map<String, Integer> map = home.getProductsAndPrices();

        Map.Entry<String, Integer> min =
                Collections.min(map.entrySet(), Map.Entry.comparingByValue());

        Map.Entry<String, Integer> max =
                Collections.max(map.entrySet(), Map.Entry.comparingByValue());

        System.out.println("Lowest Price Product: " + min);
        System.out.println("Highest Price Product: " + max);

        driver.findElement(
                org.openqa.selenium.By.linkText(min.getKey())
        ).click();

        ArrayList<String> tabs =
                new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tabs.get(1));

        ProductPage product = new ProductPage(driver);
        product.printAboutItem();
    }
}