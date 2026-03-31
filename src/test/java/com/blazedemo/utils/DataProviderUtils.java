package com.blazedemo.utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

	@DataProvider(name="bookingDetails")
	public Object[][] data(){

	    return new Object[][]{

	        {
	            "John Doe",
	            "123 Main St",
	            "New York",
	            "NY",
	            "10001",
	            "American Express",
	            "123412341234",
	            "10",
	            "2035",
	            "John Doe"
	        }
	    };
		
		
	}
	
	
	
	
	
	
}
