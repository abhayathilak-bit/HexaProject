package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class KidsWear extends BaseTest {
	WebDriver driver ; 
	
	
@Test	
public void onlineShopping() throws InterruptedException {
		driver = new ChromeDriver();
		driver.navigate().to("https://hexaclothes.netlify.app/");
		//Simple alert
		
		WebElement kidsProduct  = driver.findElement(By.linkText("Kids Wear"));
		kidsProduct.click(); // simple alert popup
	    Thread.sleep(2000);
        WebElement kidsTshirt  = driver.findElement(By.xpath("//button[normalize-space()='Add to Cart']"));
        kidsTshirt.click(); // simple alert popup
        Thread.sleep(2000);
        
       WebElement cart = driver.findElement(By.xpath("//a[@href='/cart']"));
      cart.click();

       Thread.sleep(2000);
       
       WebElement proceedtoCheckout  = driver.findElement(By.xpath("//button[normalize-space()='Proceed to Checkout']"));
       proceedtoCheckout.click(); // simple alert popup WebElement shippingInformationFirstname  = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
       WebElement shippingInformationFirstname  = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
       shippingInformationFirstname.sendKeys("Abhaya");// simple alert popup
       WebElement lastName  = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
       lastName.sendKeys("thilak");// 
       WebElement emailAddress  = driver.findElement(By.xpath("//input[@placeholder='Email Address']"));
       emailAddress.sendKeys("abhayathilak@gmail.com");
       WebElement address  = driver.findElement(By.xpath("//input[@placeholder='Address']"));
       address.sendKeys("padinhare kuyyalil house");
       WebElement city = driver.findElement(By.xpath("//input[@placeholder='City']"));
       city.sendKeys("kannur");
       WebElement postalCode = driver.findElement(By.xpath("//input[@placeholder='Postal Code']"));
       postalCode.sendKeys("670672");
       WebElement country = driver.findElement(By.xpath("//select"));
       Select select = new Select(country);
       select.selectByValue("US");
       WebElement cardNumber  = driver.findElement(By.xpath("//input[@placeholder='Card Number']"));
       cardNumber.sendKeys("123456789");
       WebElement cardHolderName  = driver.findElement(By.xpath("//input[@placeholder='Cardholder Name']"));
       cardHolderName .sendKeys("abhayathilak");
       WebElement expireDate  = driver.findElement(By.xpath("//input[@placeholder='MM/YY']"));
       expireDate .sendKeys("12/30");
       WebElement cvc  = driver.findElement(By.xpath("//input[@placeholder='CVC']"));
       cvc.sendKeys("256");
       WebElement placeOrderBtn = driver.findElement(By.xpath("//button[text()='Place Order']"));
       placeOrderBtn.click();
       
       Thread.sleep(3000);

       // Print current URL after placing order
       System.out.println("Current URL : " + driver.getCurrentUrl());

       System.out.println("Checkout completed successfully.");

       driver.quit();
   }

       

}
      