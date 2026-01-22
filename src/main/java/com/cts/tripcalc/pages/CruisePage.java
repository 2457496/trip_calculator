package com.cts.tripcalc.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class CruisePage {
    
    private static final Logger logger = LogManager.getLogger(CruisePage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    
    private WebElement cruisesTab;
    private WebElement cruiseLineDropdown;
    private WebElement cruiseShipDropdown;
    private WebElement searchCruisesButton;
    private WebElement cruiseGrid;
    private List<WebElement> languageTags;
    private WebElement passengersValue;
    private WebElement crewValue;
    private WebElement launchYearValue;
    
    public CruisePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }
    
    public void clickCruisesTab() {
        // TODO: Implement
    }
    
    public void selectCruiseLine(String cruiseLine) {
        // TODO: Implement
    }
    
    public void selectCruiseShip(String cruiseShip) {
        // TODO: Implement
    }
    
    public void clickSearchCruises() {
        // TODO: Implement
    }
    
    public List<String> getLanguages() {
        // TODO: Implement
        return null;
    }
    
    public Map<String, String> getShipDetails() {
        // TODO: Implement
        return null;
    }
    
    public void searchCruise(String cruiseLine, String cruiseShip) {
        // TODO: Implement
    }
    
    public boolean isCruisesTabDisplayed() {
        // TODO: Implement
        return false;
    }
    
    public boolean isCruiseDetailsDisplayed() {
        // TODO: Implement
        return false;
    }
    
    public void printCruiseDetails(List<String> languages, Map<String, String> shipDetails) {
        // TODO: Implement
    }
}