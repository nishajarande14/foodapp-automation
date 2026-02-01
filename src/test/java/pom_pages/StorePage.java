package pom_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class StorePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By loginBtn = By.linkText("Login & Signup");
    private By browseRestaurantBtn = By.linkText("Browse Restaurant");

    public StorePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void clickBrowseRestaurant() {
        wait.until(ExpectedConditions.elementToBeClickable(browseRestaurantBtn)).click();
    }
}
