package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class CrossBrowserTesting  {
	WebDriver driver;
	@Parameters("browser") // passing parameter from xml
	@Test
	
	public void launchbrowser(String browserName) {
		if (browserName.equalsIgnoreCase("Chrome")) {
			driver =new ChromeDriver();
			
		}
	
		else if(browserName.equalsIgnoreCase("Firefox")) {
			driver =new FirefoxDriver();
		}
	
		else if(browserName.equalsIgnoreCase("Edge")) {
			driver =new EdgeDriver();
	}
	
		driver.get("https://hexaclothes.netlify.app/");
		System.out.println("Test running on"+browserName);
		driver.quit();
		
		
}
}
