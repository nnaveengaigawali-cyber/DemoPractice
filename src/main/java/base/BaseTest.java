package base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import java.lang.reflect.Method;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtentManager;
import utils.ScreenshotUtil;
import utils.WebDriverFactory;

public class BaseTest {
	
	protected WebDriver driver;

    protected static ExtentReports extent;
    protected static ExtentTest test;

    // START REPORT
    @BeforeSuite
    public void startReport() {

        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setUp(Method method) {

        // Existing driver setup (NO CHANGE)
        driver = WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        driver.get("https://bstackdemo.com/");

        // Create test in report
        test = extent.createTest(method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        // Capture result
        if (result.getStatus() == ITestResult.FAILURE) {

            test.fail(result.getThrowable());

            String path = ScreenshotUtil.capture(driver);
            test.addScreenCaptureFromPath(path);

        } else if (result.getStatus() == ITestResult.SUCCESS) {

            test.pass("Test Passed");

        } else if (result.getStatus() == ITestResult.SKIP) {

            test.skip("Test Skipped");
        }

        // Existing driver quit (NO CHANGE)
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {

        extent.flush();
    }

}
