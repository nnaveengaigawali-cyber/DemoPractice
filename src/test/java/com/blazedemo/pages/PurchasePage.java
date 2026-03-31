package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {
	
	 WebDriver driver;

	    By name = By.id("inputName");
	    By address = By.id("address");
	    By city = By.id("city");
	    By state = By.id("state");
	    By zipcode = By.id("zipCode");
	    By cardtype = By.id("cardType");
	    By ccnumber = By.id("creditCardNumber");
	    By month = By.id("creditCardMonth");
	    By year = By.id("creditCardYear");
	    By nameoncard = By.id("nameOnCard");

	    By purchasebutton = By.cssSelector("input[value='Purchase Flight']");

	    public PurchasePage(WebDriver driver){
	        this.driver = driver;
	    }

	    public void passangerDetails(String pname,String paddress,String pcity,
	                                 String pstate,String pzipcode,String pcardtype,
	                                 String pccnumber,String pmonth,String pyear,
	                                 String pnameoncard){

	        driver.findElement(name).sendKeys(pname);
	        driver.findElement(address).sendKeys(paddress);
	        driver.findElement(city).sendKeys(pcity);
	        driver.findElement(state).sendKeys(pstate);
	        driver.findElement(zipcode).sendKeys(pzipcode);

	        new Select(driver.findElement(cardtype))
	                .selectByVisibleText(pcardtype);

	        driver.findElement(ccnumber).sendKeys(pccnumber);
	        driver.findElement(month).sendKeys(pmonth);
	        driver.findElement(year).sendKeys(pyear);
	        driver.findElement(nameoncard).sendKeys(pnameoncard);
	    }

	    public void purchase(){
	        driver.findElement(purchasebutton).click();
	    }
}
