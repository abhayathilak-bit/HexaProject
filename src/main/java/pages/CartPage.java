package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) { // constructor 
        this.driver = driver;
    }

    // Add To Cart button locate 
    By topRatedProduct = By.xpath("//button[text()='Add to Cart']");
    By womenWestern = By.xpath("//button[contains(@class,'bg-orange-600')]");

    // Cart
    By cart = By.xpath("//a[@href='/cart']");
    By checkout = By.xpath("//button[text()='Proceed to Checkout']");

    // Shipping Information
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By email = By.xpath("//input[@placeholder='Email Address']");
    By address = By.xpath("//input[@placeholder='Address']");
    By city = By.xpath("//input[@placeholder='City']");
    By postalCode = By.xpath("//input[@placeholder='Postal Code']");
    By country = By.xpath("//select");

    // Payment Information
    By cardNumber = By.xpath("//input[@placeholder='Card Number']");
    By cardHolder = By.xpath("//input[@placeholder='Cardholder Name']");
    By expiry = By.xpath("//input[@placeholder='MM/YY']");
    By cvc = By.xpath("//input[@placeholder='CVC']");

    // Place Order
    By placeOrder = By.xpath("//button[text()='Place Order']");

    // Methods

    public void clickTopRatedProduct() {
        driver.findElement(topRatedProduct).click();
    }

    public void clickWomenWestern() {
        driver.findElement(womenWestern).click();
    }

    public void openCart() {
        driver.findElement(cart).click();
    }

    public void clickCheckout() {
        driver.findElement(checkout).click();
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterAddress(String add) {
        driver.findElement(address).sendKeys(add);
    }

    public void enterCity(String cityName) {
        driver.findElement(city).sendKeys(cityName);
    }

    public void enterPostalCode(String code) {
        driver.findElement(postalCode).sendKeys(code);
    }

    public void selectCountry(String value) { //dropdown button selection 
        WebElement dropdown = driver.findElement(country); // object creation 
        Select select = new Select(dropdown);
        select.selectByValue(value);
    }

    public void enterCardNumber(String cardNo) {
        driver.findElement(cardNumber).sendKeys(cardNo);
    }

    public void enterCardHolder(String holder) {
        driver.findElement(cardHolder).sendKeys(holder);
    }

    public void enterExpiry(String exp) {
        driver.findElement(expiry).sendKeys(exp);
    }

    public void enterCVC(String code) {
        driver.findElement(cvc).sendKeys(code);
    }

    public void clickPlaceOrder() {
        driver.findElement(placeOrder).click();
    }

    // Complete Checkout

    public void checkout(String fname,String lname,String mail,String add,String cityName,String pin,String countryValue,String cardNo,String holder,String exp,String cvcCode) {

        clickTopRatedProduct();
        clickWomenWestern();
        openCart();
        clickCheckout();

        enterFirstName(fname);
        enterLastName(lname);
        enterEmail(mail);
        enterAddress(add);
        enterCity(cityName);
        enterPostalCode(pin);
        selectCountry(countryValue);

        enterCardNumber(cardNo);
        enterCardHolder(holder);
        enterExpiry(exp);
        enterCVC(cvcCode);

        clickPlaceOrder();
    }

}