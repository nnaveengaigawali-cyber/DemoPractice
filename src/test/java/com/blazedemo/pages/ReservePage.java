package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage {
	 WebDriver driver;

	    By selectFlight = By.cssSelector("input[value='Choose This Flight']");

	    public ReservePage(WebDriver driver){
	        this.driver = driver;
	    }

	    public void selectFlight(){

	        driver.findElements(selectFlight).get(0).click();
	    }
	
}
