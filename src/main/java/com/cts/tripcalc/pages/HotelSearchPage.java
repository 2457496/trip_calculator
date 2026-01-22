package com.cts.tripcalc.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HotelSearchPage {
    
    private static final Logger logger = LogManager.getLogger(HotelSearchPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    
    private WebElement hotelsTab;
    private WebElement destinationField;
    private WebElement citySuggestion;
    private WebElement checkInDateField;
    private WebElement checkOutDateField;
    private WebElement guestsField;
    private WebElement searchButton;
    private WebElement resultsArea;
    private WebElement bodyElement;
    
    public HotelSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }
    
    public void clickHotelsTab() {
        // TODO: Implement
    }
    
    public void enterDestination(String city) {
        // TODO: Implement
    }
    
    public void enterCheckInDate(String checkInDate) {
        // TODO: Implement
    }
    
    public void enterCheckOutDate(String checkOutDate) {
        // TODO: Implement
    }
    
    public void enterGuests(int guests) {
        // TODO: Implement
    }
    
    public void clickSearchButton() {
        // TODO: Implement
    }
    
    public void searchHotels(String city, String checkInDate, String checkOutDate, int guests) {
        // TODO: Implement
    }
    
    public boolean isHotelsTabDisplayed() {
        // TODO: Implement
        return false;
    }
    
    public boolean isResultsDisplayed() {
        // TODO: Implement
        return false;
    }
}