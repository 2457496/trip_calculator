package com.cts.tripcalc.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ExtentManager - Manages Extent Reports configuration and initialization
 * Provides centralized HTML report generation with customized settings
 * 
 * @author CTS Automation Team
 * @version 1.0
 */
public class ExtentManager {
    
    private static final Logger logger = LogManager.getLogger(ExtentManager.class);
    private static ExtentReports extentReports;
    private static final String REPORT_PATH = "test-output/ExtentReports/";
    
    /**
     * Create and configure ExtentReports instance
     * 
     * @return Configured ExtentReports instance
     */
    public static ExtentReports createInstance() {
        // Create report directory if not exists
        File reportDir = new File(REPORT_PATH);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
            logger.info("Created report directory: {}", REPORT_PATH);
        }
        
        // Generate unique report file name with timestamp
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String reportPath = REPORT_PATH + "AutomationReport_" + timestamp + ".html";
        
        // Configure Spark Reporter (HTML)
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        
        // Configure report settings
        sparkReporter.config().setDocumentTitle("TripCalc Automation Test Report");
        sparkReporter.config().setReportName("Selenium Automation Framework - Test Execution Report");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setEncoding("UTF-8");
        sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
        
        // System information display
        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        
        // Add system/environment information
        extentReports.setSystemInfo("Organization", "Cognizant Technology Solutions");
        extentReports.setSystemInfo("Project", "TripCalc Automation Framework");
        extentReports.setSystemInfo("Framework", "Selenium WebDriver + TestNG + Page Object Model");
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
        extentReports.setSystemInfo("Environment", "QA");
        extentReports.setSystemInfo("Build Version", "1.0.0");
        
        logger.info("Extent Report configured successfully at: {}", reportPath);
        logger.info("Report will be generated at: {}", new File(reportPath).getAbsolutePath());
        
        return extentReports;
    }
    
    /**
     * Get ExtentReports instance
     * 
     * @return ExtentReports instance
     */
    public static ExtentReports getInstance() {
        if (extentReports == null) {
            createInstance();
        }
        return extentReports;
    }
}
