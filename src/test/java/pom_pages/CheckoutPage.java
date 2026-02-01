package pom_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;
    
    By streetField = By.id("street"); // Replace with actual ID or XPath
    By cityField = By.id("city");
    By stateField = By.id("state");
    
    
    // ===== Cash On Delivery Radio Button =====
    private By cashOnDeliveryRadio =
            By.xpath("//div[contains(text(),'Cash On delivery')]/preceding-sibling::div//ins[@class='iCheck-helper']");

    private By cashOnDeliveryDiv =
            By.xpath("//div[contains(text(),'Cash On delivery')]/preceding-sibling::div");

    // Place Order button
    By placeOrderBtn =
            By.xpath("/html/body/div[7]/div/div[2]/div/div/div/div[2]/a");

   
    
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    public void enterStreet(String street) {
        driver.findElement(streetField).sendKeys(street);
    }

    public void enterCity(String city) {
        driver.findElement(cityField).sendKeys(city);
    }

    public void enterState(String state) {
        driver.findElement(stateField).sendKeys(state);
    }

 // ===== Action: Select COD =====
    public void selectCashOnDelivery() {
        driver.findElement(cashOnDeliveryRadio).click();
    }

    // ===== Verification =====
    public boolean isCashOnDeliverySelected() {
        WebElement codDiv = driver.findElement(cashOnDeliveryDiv);
        return codDiv.getAttribute("class").contains("checked");
    }
    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }
}
