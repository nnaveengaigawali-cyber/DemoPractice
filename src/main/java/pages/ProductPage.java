package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locator for product cards
    By productCards = By.cssSelector(".shelf-item");

    // Locator for "Add to cart" button inside a product card
    By addToCartBtn = By.cssSelector(".shelf-item__buy-btn");

    // Locator for cart count
    By cartCount = By.cssSelector(".bag__quantity");
    
    public void addSingleItem() {
        addFirstProductToCart();
    }
    public void addFirstProductToCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // wait for product list
        List<WebElement> products =
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCards));

        WebElement firstProduct = products.get(0);

        WebElement addBtn = firstProduct.findElement(addToCartBtn);

        // scroll into view
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", addBtn);

        // wait clickable
        wait.until(ExpectedConditions.elementToBeClickable(addBtn));

        // click using JS (important for this site)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", addBtn);

        System.out.println("Add to cart clicked");

        // ⭐ VERY IMPORTANT — wait until cart count becomes 1
        wait.until(ExpectedConditions.textToBePresentInElementLocated(cartCount, "1"));
    }
    

    public void addMultipleProductsToCart(int count) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        for (int i = 0; i < count; i++) {

            // Re-fetch products every time (React safe)
            List<WebElement> products =
                    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCards));

            WebElement product = products.get(i);

            WebElement addBtn = product.findElement(addToCartBtn);

            // Scroll to button
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", addBtn);

            wait.until(ExpectedConditions.elementToBeClickable(addBtn));

            // JS click (bstackdemo works better with JS click)
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", addBtn);

            System.out.println("Added product index: " + i);
        }
    }

    public int getCartItems() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement countElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartCount));

        String countText = countElement.getText();

        return countText.isEmpty() ? 0 : Integer.parseInt(countText);
    }}
