package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Cart icon (to open cart panel)
    By cartIcon = By.cssSelector(".bag");;

    // Remove buttons inside cart
    By removeButtons = By.cssSelector(".shelf-item__del");

    // Cart count
    By cartCount = By.cssSelector(".bag__quantity");

    // OPEN CART
    public void openCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement cart =
            wait.until(ExpectedConditions.elementToBeClickable(cartIcon));

        cart.click();
    }
    // REMOVE ITEM
    public void removeItem(int index) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        openCart();

        List<WebElement> removeBtns =
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(removeButtons));

        if(removeBtns.size() > index) {

            removeBtns.get(index).click();

            System.out.println("Item removed from cart");
        }
    }
    

    // GET CART COUNT
    public int getCartItemCount() {

        String text = driver.findElement(cartCount).getText();

        if(text.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(text);
    }
}
