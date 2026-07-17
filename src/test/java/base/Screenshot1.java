package base;

import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.time.Duration;

import javax.imageio.ImageIO;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Screenshot1 extends BaseTest {

    @Test
    public void verifyRegistrationForm() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Login
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // Click Register
        driver.findElement(By.xpath("//a[@href='/register']")).click();

        // Wait until Registration page is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        // Fill Registration Form
        driver.findElement(By.id("email")).sendKeys("admin@123");
        driver.findElement(By.id("name")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("Admin@123");

        // Intentionally enter wrong confirm password ... negative test cases
        driver.findElement(By.id("confirmPassword")).sendKeys("Admin@12");

        // Click Register
        driver.findElement(By.xpath("//button[text()='Register']")).click();

        // Wait for Alert
        wait.until(ExpectedConditions.alertIsPresent());

        // Capture Full Screen Screenshot
        Robot robot = new Robot();

        BufferedImage image = robot.createScreenCapture(
                new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));

        ImageIO.write(image,
                "png",
                new File("C:\\Users\\abhay\\Downloads\\Screenshothexa\\AlertScreenshot.png"));

        System.out.println("Screenshot Captured Successfully");

        // Switch to Alert
        Alert alert = driver.switchTo().alert();

        // Read Alert Text
        String alertText = alert.getText();

        System.out.println("Alert Message : " + alertText);

        // Accept Alert
        alert.accept();
    }
}