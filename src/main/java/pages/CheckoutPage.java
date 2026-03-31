package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
	WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // LOCATORS
    By checkoutBtn = By.cssSelector(".buy-btn");

    By firstName = By.id("firstNameInput");
    By lastName = By.id("lastNameInput");
    By address = By.id("addressLine1Input");
    By state = By.id("provinceInput");
    By zip = By.id("postCodeInput");

    By continueBtn = By.id("checkout-shipping-continue");

    By orderPlacedMsg =
    		By.xpath("//*[contains(text(),'successfully placed')]");



    // CLICK CHECKOUT
    public void clickCheckout() {

        try {

            WebElement checkout = wait.until(
                    ExpectedConditions.presenceOfElementLocated(checkoutBtn));

            if (checkout.isDisplayed() && checkout.isEnabled()) {
                checkout.click();
            }

        } catch (Exception e) {

            System.out.println("Checkout button not clickable (possible empty cart)");
        }
    }



    // FILL CHECKOUT FORM  ⭐ (THIS WAS MISSING)
    public void fillCheckoutDetails(String fname,
                                    String lname,
                                    String addr,
                                    String st,
                                    String zipCode) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));

        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(state).sendKeys(st);
        driver.findElement(zip).sendKeys(zipCode);

        driver.findElement(continueBtn).click();
    }


    // VERIFY ORDER
    public String getOrderConfirmationMessage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement msg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'successfully placed')]")
            )
        );

        return msg.getText();
    }

}
