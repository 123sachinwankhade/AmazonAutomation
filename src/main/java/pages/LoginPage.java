package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By signIn = By.id("nav-link-accountList");
    By email = By.id("ap_email_login");
    By continueBtn = By.id("continue");
    By password = By.id("ap_password");
    By signInSubmit = By.id("signInSubmit");

    public void login(String user, String pass) {

        wait.until(ExpectedConditions.elementToBeClickable(signIn)).click();

        // Wait for email field properly
        wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        wait.until(ExpectedConditions.elementToBeClickable(email));

        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(user);

        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        wait.until(ExpectedConditions.elementToBeClickable(password));

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);

        wait.until(ExpectedConditions.elementToBeClickable(signInSubmit)).click();
    }
}