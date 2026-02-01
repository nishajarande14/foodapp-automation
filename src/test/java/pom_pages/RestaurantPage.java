package pom_pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.time.Duration;

public class RestaurantPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // + icons (your confirmed working locators)
    private By chinesePlusIcon =
        By.xpath("//*[@id='menu-list-wrapper']/div[2]/div/div/div[1]/div[2]/a[1]/i");

    private By chilliPaneerPlusIcon =
        By.xpath("//*[@id=\"menu-list-wrapper\"]/div[2]/div/div/div[2]/div[2]/a[1]/i");

    private By masalaDosaPlusIcon =
        By.xpath("//*[@id='menu-list-wrapper']/div[2]/div/div/div[4]/div[2]/a[1]/i");

    // Add to Cart button ONLY from VISIBLE popup
    private By visibleAddToCartBtn =
        By.xpath("//*[@id=\"frm-fooditem\"]/div/div[8]/div[2]/input");

    private By deliveryTimeDropdown = By.id("delivery_time");
    private By checkoutBtn = By.xpath("//*[@id=\"menu-right-content\"]/div/div/div[4]/a");


    public RestaurantPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ---------- Utilities ----------
    private void scrollAndClick(By locator) {
        WebElement element =
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void clickAddToCartFromVisiblePopup() {
        WebElement addBtn =
            wait.until(ExpectedConditions.elementToBeClickable(visibleAddToCartBtn));
        addBtn.click();

        // Wait until the popup closes
        wait.until(ExpectedConditions.invisibilityOf(addBtn));
    }

    // ---------- Food Actions ----------
    public void addChineseDish() {
        scrollAndClick(chinesePlusIcon);
        clickAddToCartFromVisiblePopup();
    }

    public void addChilliPaneer() {
        scrollAndClick(chilliPaneerPlusIcon);
        clickAddToCartFromVisiblePopup();
    }

    public void addMasalaDosa() {
        scrollAndClick(masalaDosaPlusIcon);
        clickAddToCartFromVisiblePopup();
    }

    public void selectDeliveryTime630PM() {

        WebElement dropdown =
            wait.until(ExpectedConditions.elementToBeClickable(deliveryTimeDropdown));

        Select select = new Select(dropdown);

        select.selectByVisibleText("6:30:00 pm");
    }
    

    // ---------- Checkout ----------
    public void clickCheckout() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        btn.click();
    }
}
