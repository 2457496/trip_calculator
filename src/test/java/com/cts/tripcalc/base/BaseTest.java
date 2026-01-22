package com.cts.tripcalc.base;

import com.cts.tripcalc.utils.ConfigReader;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {
    
    protected static WebDriver driver;
    protected static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    protected static WebDriverWait wait;
    protected static ExtentReports extentReports;
    protected static Logger logger = LogManager.getLogger(BaseTest.class);
    protected static ConfigReader configReader;
    
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        // TODO: Implement
    }
    
    @BeforeMethod(alwaysRun = true)
    public void setUp(ITestResult result) {
        // TODO: Implement
    }
    
    private void setupDriver(String browser) {
        // TODO: Implement
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // TODO: Implement
    }
    
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        // TODO: Implement
    }
    
    public static WebDriver getDriver() {
        return null;
    }
    
    public static ExtentTest getExtentTest() {
        return null;
    }
    
    public static WebDriverWait getWait() {
        return null;
    }
}
