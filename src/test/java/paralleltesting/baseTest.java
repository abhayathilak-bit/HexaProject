package paralleltesting;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class baseTest {




	    protected WebDriver driver;

	    @BeforeClass
	    public void initializeBrowser() {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://hexaclothes.netlify.app/");
	    }

	    @AfterClass
	    public void browserQuit() {

	        if (driver != null) {
	            driver.quit();
	        }
	    }}
	