package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

public class CheckoutTest extends BaseTest {

	 @Test
	    public void TC_007_placeOrderWithValidDetails() {

	        // LOGIN FIRST (IMPORTANT)
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.login("demouser", "testingisfun99");

	        // Add product
	        ProductPage productPage = new ProductPage(driver);
	        productPage.addFirstProductToCart();

	        // Checkout
	        CheckoutPage checkoutPage = new CheckoutPage(driver);
	        checkoutPage.clickCheckout();
	        System.out.println(driver.getCurrentUrl());
	        checkoutPage.fillCheckoutDetails("Naveen","Test","Nagpur","MH","440001");

	        // Verify order success
	        String confirmationMsg = checkoutPage.getOrderConfirmationMessage();

	        Assert.assertTrue(confirmationMsg.contains("successfully placed"));

	    }

	 @Test
	 public void TC_008_checkoutWithoutItems() {

	     CheckoutPage checkoutPage = new CheckoutPage(driver);
	     checkoutPage.clickCheckout();

	     // Validate negative scenario
	     Assert.assertFalse(driver.getCurrentUrl().contains("confirmation"),
	             "User should NOT reach confirmation page without items");
	 }

}
