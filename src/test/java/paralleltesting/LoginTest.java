package paralleltesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class LoginTest extends baseTest {

    @Test(priority = 1)
    public void loginTest() {

        driver.findElement(By.xpath("//button[text()='Login']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));

        driver.findElement(By.id("email")).sendKeys("admin@123");

        driver.findElement(By.id("password")).sendKeys("admin");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        System.out.println("Login Completed");
    }
}