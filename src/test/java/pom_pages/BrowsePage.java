package pom_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BrowsePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By locationInput = By.xpath("//*[@id=\"s\"]");
    private By thaneSuggestion = By.xpath("//li[contains(text(),'Thane, Maharashtra')]");
    private By searchIcon = By.xpath("//*[@id=\"frm_address\"]/div/div/div[2]/button/i");
    private By viewmenu =By.xpath("//*[@id=\"restuarant-list\"]/div[2]/div/div/div[1]/div/div[2]/a");

    public BrowsePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Step 1: Type location
    public void typeLocation(String location) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locationInput))
            .clear();
        driver.findElement(locationInput).sendKeys(location);
    }

    // Step 2: Select suggestion
    public void selectThaneSuggestion() {
        wait.until(ExpectedConditions.elementToBeClickable(thaneSuggestion)).click();
    }

    // Step 3: Click search icon
    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
    }
    
 // Step 3: Click view menu button
    public void clickviewmenu() {
        wait.until(ExpectedConditions.elementToBeClickable(viewmenu)).click();
    }
}