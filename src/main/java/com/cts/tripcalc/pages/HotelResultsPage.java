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

public class HotelResultsPage {
    
    private static final Logger logger = LogManager.getLogger(HotelResultsPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    
    private WebElement elevatorFilterCheckbox;
    private WebElement applyFiltersButton;
    private WebElement sortDropdown;
    private List<WebElement> hotelCards;
    private WebElement resultsArea;
    
    public HotelResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }
    
    public void applyElevatorFilter() {
        // TODO: Implement
    }
    
    public void clickApplyFilters() {
        // TODO: Implement
    }
    
    public void sortByUserRating() {
        // TODO: Implement
    }
    
    public List<Map<String, String>> getTopHotels(int count, int nights) {
        // TODO: Implement
        return null;
    }
    
    public void printTopHotels(List<Map<String, String>> hotels) {
        // TODO: Implement
    }
    
    public int getHotelResultsCount() {
        // TODO: Implement
        return 0;
    }
    
    public boolean isElevatorFilterSelected() {
        // TODO: Implement
        return false;
    }
    
    public String getCurrentSortOption() {
        // TODO: Implement
        return null;
    }
    
    public void printHotelDetails(List<Map<String, String>> hotels) {
        // TODO: Implement
    }
}