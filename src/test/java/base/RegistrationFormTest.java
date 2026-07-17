package base;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import pages.RegistrationForm;

public class RegistrationFormTest extends BaseTest {

    RegistrationForm registrationPage;

    @Test
    public void verifyRegistrationForm() {

        registrationPage = new RegistrationForm(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        registrationPage.clickLogin();
        registrationPage.clickRegisterLink();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.id("name")));

        registrationPage.enterEmail("admin123@gmail.com");
        registrationPage.enterName("Admin");
        registrationPage.enterPassword("Admin@123");
        registrationPage.enterConfirmPassword("Admin@123");

        registrationPage.clickRegisterButton();
    }
}