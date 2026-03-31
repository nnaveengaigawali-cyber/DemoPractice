package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {
	WebDriver driver;

    By confirmationText = By.tagName("h1");

    public ConfirmationPage(WebDriver driver){
        this.driver = driver;
    }

    public boolean isBookingSuccessful(){

        return driver.findElement(confirmationText)
                .getText()
                .contains("Thank you");
    }

}
