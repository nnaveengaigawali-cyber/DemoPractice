package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="signin")
    WebElement signIn;

    @FindBy(xpath="//input[@id='react-select-2-input']")
    WebElement usernameField;

    @FindBy(xpath="//input[@id='react-select-3-input']")
    WebElement passwordField;

    @FindBy(id="login-btn")
    WebElement loginBtn;

    @FindBy(id="error")
    WebElement errorMsg;

    public void login(String username, String password) {
    	// open login popup
        wait.until(ExpectedConditions.elementToBeClickable(signIn)).click();

        // CLICK USERNAME DROPDOWN ARROW
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#username"))).click();

        // SELECT USERNAME
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='username']//following::div[text()='" + username + "'][1]")))
                .click();


        // CLICK PASSWORD DROPDOWN
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#password"))).click();

        // SELECT PASSWORD
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='password']//following::div[text()='" + password + "'][1]")))
                .click();

        // CLICK LOGIN
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
        System.out.println("URL after login = " + driver.getCurrentUrl());
        // WAIT UNTIL LOGIN MODAL CLOSES
        wait.until(ExpectedConditions.invisibilityOf(signIn));
    }
    
    public String getErrorMessage() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("api-error"))
            );
            return error.getText();
        } catch (Exception e) {
            return ""; // return empty if error not found
        }}}
