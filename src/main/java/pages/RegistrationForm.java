
	package pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class RegistrationForm {

	    WebDriver driver;

	    public RegistrationForm(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Locators
	    By loginBtn = By.xpath("//button[normalize-space()='Login']");
	    By registerLink = By.xpath("//a[@href='/register']");
	    By email = By.id("email");
	    By name = By.id("name");
	    By password = By.id("password");
	    By confirmPassword = By.id("confirmPassword");
	    By registerBtn = By.xpath("//button[text()='Register']");

	    // Methods
	    public void clickLogin() {
	        driver.findElement(loginBtn).click();
	    }

	    public void clickRegisterLink() {
	        driver.findElement(registerLink).click();
	    }

	    public void enterEmail(String emailId) {
	        driver.findElement(email).sendKeys(emailId);
	    }

	    public void enterName(String userName) {
	        driver.findElement(name).sendKeys(userName);
	    }

	    public void enterPassword(String pwd) {
	        driver.findElement(password).sendKeys(pwd);
	    }

	    public void enterConfirmPassword(String confirmPwd) {
	        driver.findElement(confirmPassword).sendKeys(confirmPwd);
	    }

	    public void clickRegisterButton() {
	        driver.findElement(registerBtn).click();
	    }

	    // Complete Registration
	    public void register(String emailId, String userName, String pwd, String confirmPwd) {

	        clickLogin();
	        clickRegisterLink();
	        enterEmail(emailId);
	        enterName(userName);
	        enterPassword(pwd);
	        enterConfirmPassword(confirmPwd);
	        clickRegisterButton();
	    }
	}

