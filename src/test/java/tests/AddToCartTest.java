package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest{
	
	@Test
	public void TC_004_addSingleItemToCart() {

	    ProductPage productPage = new ProductPage(driver);

	    productPage.addFirstProductToCart();

	    int count = productPage.getCartItems();

	    Assert.assertEquals(count, 1);
	}
	@Test
	public void TC_005_addMultipleItemsToCart() {

	    ProductPage productPage = new ProductPage(driver);

	    productPage.addMultipleProductsToCart(3);

	    int count = productPage.getCartItems();

	    Assert.assertEquals(count, 3);
	}

	@Test
	public void TC_006_removeItemFromCart() {

	    ProductPage productPage = new ProductPage(driver);

	    // add 2 products
	    productPage.addMultipleProductsToCart(2);

	    CartPage cartPage = new CartPage(driver);

	    // remove first item
	    cartPage.removeItem(0);

	    int cartItems = cartPage.getCartItemCount();

	    System.out.println("Cart Items After Remove: " + cartItems);

	    Assert.assertEquals(cartItems, 1, "Cart should have 1 item after removal");
	}
}
