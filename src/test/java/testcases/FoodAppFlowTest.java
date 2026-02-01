package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.*;

import pom_pages.*;
import utilities.*;

public class FoodAppFlowTest {

    WebDriver driver;
    ExtentReports extent = ExtentManager.getReport();
    ExtentTest test;
    Logger log = LogManager.getLogger(FoodAppFlowTest.class);

    @Test
    public void completeFoodOrderFlow() throws Exception {

        test = extent.createTest("Food App Order Flow");

        log.info("Launching browser");
        test.info("Launching browser");
        driver = DriverFactory.initDriver();

        log.info("Opening application URL");
        test.info("Opening application URL");
        driver.get(ConfigReader.get("url"));

        // Login
        log.info("Clicking login");
        test.info("Clicking login");
        StorePage store = new StorePage(driver);
        store.clickLogin();

        log.info("Entering credentials");
        test.info("Entering credentials");
        LoginPage login = new LoginPage(driver);
        login.login(TestData.username, TestData.password);
        test.pass("Login successful");

        // Browse
        log.info("Browsing restaurant");
        test.info("Browsing restaurant");
        store.clickBrowseRestaurant();

        BrowsePage browse = new BrowsePage(driver);
        browse.typeLocation("Thane");
        browse.clickSearch();
        browse.clickviewmenu();
        test.pass("Restaurant selected");

        // Checkout
        log.info("Proceeding to checkout");
        test.info("Proceeding to checkout");
        RestaurantPage restaurant = new RestaurantPage(driver);
        restaurant.addChineseDish();
        restaurant.selectDeliveryTime630PM();
        restaurant.clickCheckout();
        
        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.enterStreet("LBS Road");
       
        checkout.enterCity("Thane");
       
        checkout.enterState("Maharashtra");
        

        test.pass("Order flow completed");
        log.info("Test completed successfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            log.info("Browser closed");
        }
        extent.flush();
    }
}
