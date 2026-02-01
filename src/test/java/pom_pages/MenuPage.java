package pom_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MenuPage {

    WebDriver driver;

    By addItem = By.xpath("(//span[text()='+'])[1]");

    public MenuPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addItemToCart() {
        driver.findElement(addItem).click();
    }
}
