package com.blazedemo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.blazedemo.pages.ConfirmationPage;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;
import com.blazedemo.utils.DataProviderUtils;
import com.blazedemo.utils.baseTest;

public class flightApplicationTest1 extends baseTest{
	@Test(dataProvider="bookingDetails",
		      dataProviderClass=DataProviderUtils.class)

		public void completeBooking(String name,String address,String city,String state,
		                            String zipcode,String cardtype,String ccnumber,
		                            String month,String year,String nameoncard){

		    HomePage home = new HomePage(driver);
		    home.searchFlight("Boston","New York");

		    ReservePage reserve = new ReservePage(driver);
		    reserve.selectFlight();

		    PurchasePage purchase = new PurchasePage(driver);
		    purchase.passangerDetails(name,address,city,state,zipcode,
		            cardtype,ccnumber,month,year,nameoncard);

		    purchase.purchase();

		    ConfirmationPage confirm = new ConfirmationPage(driver);

		    Assert.assertTrue(confirm.isBookingSuccessful());
		
	}
	

}
