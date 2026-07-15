package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Home page Login button
    By homeLoginBtn = By.xpath("//button[text()='Login']");

    // Login popup fields
    By email = By.id("email");
    By password = By.id("password");

    // Submit Login button inside popup
    By submitLoginBtn = By.xpath("//button[@type='submit']");

    public void clickHomeLogin() {
        driver.findElement(homeLoginBtn).click();
    }

    public void enterEmail(String emailId) {
        driver.findElement(email).sendKeys(emailId);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickSubmitLogin() {
        driver.findElement(submitLoginBtn).click();
    }

    public void login(String emailId, String pwd) {

        clickHomeLogin();          // First open the login popup
        enterEmail(emailId);
        enterPassword(pwd);
        clickSubmitLogin();        // Then submit
    }
}