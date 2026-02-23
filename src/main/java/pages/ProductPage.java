package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By aboutSection = By.id("feature-bullets");

    public void printAboutItem() {
        String about = driver.findElement(aboutSection).getText();
        System.out.println("ABOUT ITEM:");
        System.out.println(about);
    }
}