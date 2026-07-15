package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationForm {



	 WebDriver driver;
	    WebDriverWait wait;

	    @BeforeMethod
	    public void setup() {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://hexaclothes.netlify.app");

	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    @Test
	    public void verifyRegistrationForm() {

	        Map<String, Boolean> elements = new HashMap<>();

	        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

	        driver.findElement(By.xpath("//a[@href='/register']")).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

	        WebElement emailField = driver.findElement(By.id("email"));
	        emailField.sendKeys("admin123@gmail.com");
	        elements.put("EmailField", emailField.isDisplayed());

	        WebElement nameField = driver.findElement(By.id("name"));
	        nameField.sendKeys("Admin");
	        elements.put("NameField", nameField.isDisplayed());

	        WebElement passwordField = driver.findElement(By.id("password"));
	        passwordField.sendKeys("Admin@123");
	        elements.put("PasswordField", passwordField.isDisplayed());

	        WebElement confirmPasswordField = driver.findElement(By.id("confirmPassword"));
	        confirmPasswordField.sendKeys("Admin@123");
	        elements.put("ConfirmPasswordField", confirmPasswordField.isDisplayed());

	        driver.findElement(By.xpath("//button[text()='Register']")).click();

	        System.out.println(elements);
	    }

	    @AfterMethod
	    public void tearDown() {

	        driver.quit();
	    }
	}