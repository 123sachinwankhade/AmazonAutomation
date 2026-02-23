package pages;

import java.util.*;
import org.openqa.selenium.*;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.id("twotabsearchtextbox");
    By searchBtn = By.id("nav-search-submit-button");
    By productNames = By.xpath("//span[@class='a-size-medium a-color-base a-text-normal']");
    By productPrices = By.xpath("//span[@class='a-price-whole']");

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();
    }

    public Map<String, Integer> getProductsAndPrices() {

        Map<String, Integer> productMap = new HashMap<>();

        List<WebElement> products = driver.findElements(
                By.xpath("//div[@data-component-type='s-search-result']")
        );

        System.out.println("Total product blocks found: " + products.size());

        for (WebElement product : products) {

            try {

                List<WebElement> nameElement = product.findElements(
                        By.xpath(".//h2//span")
                );

                List<WebElement> priceElement = product.findElements(
                        By.xpath(".//span[@class='a-price-whole']")
                );

                if (nameElement.size() > 0 && priceElement.size() > 0) {

                    String name = nameElement.get(0).getText();
                    String priceText = priceElement.get(0).getText()
                            .replace(",", "")
                            .replace(".", "")
                            .trim();

                    if (!priceText.isEmpty()) {

                        int price = Integer.parseInt(priceText);
                        productMap.put(name, price);

                        System.out.println(name + " -> " + price);
                    }
                }

            } catch (Exception e) {
                System.out.println("Skipping one product block");
            }
        }

        return productMap;
    }
}