package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void TC_001_validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // Wait for the products page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'shelf-item')]"))
        );

        // Assert product element is displayed
        Assert.assertTrue(productElement.isDisplayed(), "Products page not loaded after login");
    }

    @Test
    public void TC_002_invalidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_user", "testingisfun99");

        String errorMessage = loginPage.getErrorMessage();

        Assert.assertTrue(errorMessage.toLowerCase().contains("locked"));
    }

}
