package pages;



	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;

	public class KidsWearPages{

	    WebDriver driver;

	    public KidsWearPages(WebDriver driver) {

	        this.driver = driver;
	    }

	    // First Add to Cart Button
	    By addToCartBtn = By.xpath("(//button[text()='Add to Cart'])[1]");

	    // Cart Icon
	    By cartIcon = By.xpath("//a[contains(@href,'cart')]");

	    public void clickAddToCart() {

	        driver.findElement(addToCartBtn).click();
	    }

	    public void clickCart() {

	        driver.findElement(cartIcon).click();
	    }

	}

