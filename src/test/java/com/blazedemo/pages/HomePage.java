package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class HomePage {
	
	WebDriver driver;

    By departurecity = By.name("fromPort");
    By destinationcity = By.name("toPort");
    By findFlights = By.cssSelector("input[value='Find Flights']");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public void searchFlight(String from,String to){

        new Select(driver.findElement(departurecity))
                .selectByVisibleText(from);

        new Select(driver.findElement(destinationcity))
                .selectByVisibleText(to);

        driver.findElement(findFlights).click();
    }
	
}
