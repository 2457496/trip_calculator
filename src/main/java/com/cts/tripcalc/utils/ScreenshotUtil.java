package com.cts.tripcalc.utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil - Utility class for capturing screenshots
 * Provides screenshot capture functionality for failed test cases
 * 
 * @author CTS Automation Team
 * @version 1.0
 */
public class ScreenshotUtil {
    
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_PATH = "test-output/Screenshots/";
    
    /**
     * Capture screenshot and save to file
     * 
     * @param driver WebDriver instance
     * @param testName Name of the test method
     * @return Screenshot file path (relative path for Extent Reports)
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            logger.warn("WebDriver is null. Cannot capture screenshot.");
            return null;
        }
        
        try {
            // Create screenshots directory if not exists
            File screenshotDir = new File(SCREENSHOT_PATH);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
                logger.info("Created screenshot directory: {}", SCREENSHOT_PATH);
            }
            
            // Generate unique screenshot file name
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String screenshotPath = SCREENSHOT_PATH + fileName;
            
            // Capture screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(screenshotPath);
            
            // Copy screenshot to destination
            FileUtils.copyFile(sourceFile, destinationFile);
            
            logger.info("Screenshot captured successfully: {}", screenshotPath);
            
            // Return relative path for Extent Reports
            return "./../Screenshots/" + fileName;
            
        } catch (IOException e) {
            logger.error("Failed to capture screenshot for test: {}", testName, e);
            return null;
        } catch (Exception e) {
            logger.error("Unexpected error while capturing screenshot: {}", testName, e);
            return null;
        }
    }
    
    /**
     * Capture screenshot with custom file name
     * 
     * @param driver WebDriver instance
     * @param fileName Custom file name (without extension)
     * @return Screenshot file path
     */
    public static String captureScreenshotWithCustomName(WebDriver driver, String fileName) {
        return captureScreenshot(driver, fileName);
    }
    
    /**
     * Get absolute screenshot path
     * 
     * @return Absolute path to screenshot directory
     */
    public static String getScreenshotDirectory() {
        return new File(SCREENSHOT_PATH).getAbsolutePath();
    }
}
