# TripCalc Selenium Automation Framework

## 📋 Overview
**Industry-standard Selenium automation framework** built using **Java 8**, **Selenium WebDriver**, **TestNG**, and **Page Object Model (POM)** design pattern with **PageFactory** implementation.

**Organization:** Cognizant Technology Solutions  
**Project:** TripCalc Automation Framework  
**Version:** 1.0.0  
**Author:** CTS Automation Team

---

## 🏗️ Framework Architecture

### Design Patterns
- **Page Object Model (POM)** - Separates page structure from test logic
- **PageFactory** - Lazy initialization of web elements using `@FindBy`
- **Singleton Pattern** - For configuration and report management
- **Factory Pattern** - For WebDriver initialization

### Tech Stack
- **Java:** 8
- **Selenium WebDriver:** 4.16.1
- **TestNG:** 7.8.0
- **Maven:** Build and dependency management
- **WebDriverManager:** 5.6.3 (Automatic driver management)
- **Extent Reports:** 5.1.1 (HTML reporting)
- **Log4j:** 2.22.0 (Logging framework)
- **Apache Commons IO:** 2.15.1 (File operations)

---

## 📁 Project Structure

```
selenium-automation-framework/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com.cts.tripcalc/
│   │           ├── base/
│   │           │   └── BaseTest.java              # Base test class with setup/teardown
│   │           ├── pages/
│   │           │   ├── HotelSearchPage.java       # Hotel search page object
│   │           │   ├── HotelResultsPage.java      # Hotel results page object
│   │           │   └── CruisePage.java            # Cruise page object
│   │           └── utils/
│   │               ├── ConfigReader.java          # Configuration properties reader
│   │               ├── ExtentManager.java         # Extent Reports manager
│   │               └── ScreenshotUtil.java        # Screenshot capture utility
│   │
│   └── test/
│       ├── java/
│       │   └── com.cts.tripcalc.tests/
│       │       ├── HotelTest.java                 # Hotel test cases
│       │       └── CruiseTest.java                # Cruise test cases
│       └── resources/
│           ├── config.properties                   # Application configuration
│           ├── testng.xml                          # TestNG suite configuration
│           └── log4j2.xml                          # Log4j configuration
│
├── test-output/
│   ├── ExtentReports/                              # HTML test reports
│   ├── Screenshots/                                # Failure screenshots
│   └── logs/                                       # Execution logs
│
├── pom.xml                                         # Maven project configuration
└── README.md                                       # Project documentation
```

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK 8** or higher installed
- **Maven 3.6+** installed
- **Chrome browser** installed (or configure another browser in config.properties)
- **IDE** (IntelliJ IDEA / Eclipse) recommended

### Installation

1. **Clone/Download the project**
   ```bash
   cd c:\trip
   ```

2. **Import as Maven project in your IDE**
   - File → Open → Select `pom.xml`
   - Maven will automatically download dependencies

3. **Verify Maven installation**
   ```bash
   mvn --version
   ```

4. **Download dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

---

## ⚙️ Configuration

### config.properties
Located at: `src/test/resources/config.properties`

```properties
# Browser Configuration
browser=chrome

# Application URL
url=https://tripcalc12.vercel.app

# Test Data
city=Nairobi
guests=4

# Cruise Configuration
cruise.line=Royal Caribbean
cruise.ship=Symphony of the Seas
```

### testng.xml
Located at: `src/test/resources/testng.xml`

Controls test execution order, parallel execution, and test grouping.

---

## 🧪 Test Execution

### Option 1: Run via Maven (Recommended)
```bash
# Run all tests
mvn clean test

# Run specific test class
mvn clean test -Dtest=HotelTest

# Run with custom browser
mvn clean test -Dbrowser=chrome

# Run TestNG suite
mvn clean test -DsuiteXmlFile=testng.xml
```

### Option 2: Run via TestNG XML
- Right-click on `testng.xml` → Run As → TestNG Suite

### Option 3: Run via IDE
- Right-click on test class → Run As → TestNG Test

---

## 📊 Test Reports

### Extent Reports (HTML)
- **Location:** `test-output/ExtentReports/AutomationReport_<timestamp>.html`
- **Features:**
  - Test execution summary
  - Pass/Fail status with color coding
  - Step-by-step logs
  - Screenshots on failure
  - System information
  - Execution time

### Screenshots
- **Location:** `test-output/Screenshots/`
- **Captured on:** Test failures automatically
- **Format:** PNG with timestamp

### Logs
- **Location:** `test-output/logs/automation.log`
- **Format:** Timestamp, thread, log level, class, message
- **Rotation:** Daily or when file reaches 10MB

---

## 📝 Test Scenarios

### Hotel Search Tests

#### Test 1: Hotel Search with Filters and Sorting
**Steps:**
1. Navigate to Hotels tab
2. Search hotels in Nairobi for 4 guests, 5 nights starting tomorrow
3. Apply elevator filter
4. Sort by highest user rating
5. Extract top 3 hotels with:
   - Hotel name
   - Rating
   - Charges per night
   - Total amount (5 nights)
6. Verify and display results

**Expected Result:** Top 3 hotels displayed with complete details

#### Test 2: Verify Search Returns Results
**Steps:**
1. Perform hotel search with configured parameters
2. Verify results are displayed
3. Verify at least one hotel is returned

**Expected Result:** Search results displayed successfully

---

### Cruise Tests

#### Test 1: Cruise Search and Details Extraction
**Steps:**
1. Navigate to Cruises tab
2. Select cruise line: Royal Caribbean
3. Select ship: Symphony of the Seas
4. Retrieve languages offered (stored in List)
5. Retrieve ship details:
   - Passengers capacity
   - Crew members
   - Launch year
6. Verify and display all details

**Expected Result:** All cruise information displayed correctly

#### Test 2: Verify Languages Available
**Steps:**
1. Search for cruise
2. Verify languages list is not empty
3. Display all languages

**Expected Result:** At least one language is available

#### Test 3: Verify Ship Details Complete
**Steps:**
1. Search for cruise
2. Verify all ship details are present
3. Verify no fields are empty

**Expected Result:** All ship details available and complete

---

## 🔧 Framework Features

### BaseTest Class
- ✅ WebDriver initialization using WebDriverManager
- ✅ ThreadLocal WebDriver for parallel execution support
- ✅ Extent Reports setup and teardown
- ✅ Screenshot capture on test failure
- ✅ Configuration loading
- ✅ Browser management
- ✅ TestNG annotations (@BeforeSuite, @BeforeMethod, @AfterMethod, @AfterSuite)

### Page Object Model
- ✅ PageFactory with @FindBy annotations
- ✅ No `driver.findElement` in test classes
- ✅ Reusable methods for all page actions
- ✅ Explicit waits for element synchronization
- ✅ JavaScriptExecutor for reliable clicks
- ✅ Comprehensive logging

### Utilities
- ✅ **ConfigReader:** Properties file management
- ✅ **ExtentManager:** HTML report generation
- ✅ **ScreenshotUtil:** Failure screenshot capture
- ✅ **Log4j:** Console and file logging

### Best Practices Implemented
- ✅ No hardcoded values (config-driven)
- ✅ Proper exception handling
- ✅ Meaningful variable names
- ✅ Comprehensive comments and JavaDoc
- ✅ Corporate coding standards
- ✅ Thread-safe design for parallel execution
- ✅ Modular and maintainable code structure

---

## 📈 Execution Flow

```
1. BeforeSuite
   ├── Initialize Extent Reports
   └── Set system information

2. BeforeMethod (for each test)
   ├── Load configuration
   ├── Initialize WebDriver (Chrome)
   ├── Navigate to application URL
   └── Create Extent Test instance

3. Test Execution
   ├── Initialize Page Objects
   ├── Perform test steps
   ├── Log each step to Extent Report
   └── Assert expected results

4. AfterMethod (for each test)
   ├── Capture screenshot if test failed
   ├── Attach screenshot to report
   ├── Log test result (PASS/FAIL)
   └── Quit WebDriver

5. AfterSuite
   ├── Flush Extent Reports
   └── Generate final HTML report
```

---

## 🐛 Troubleshooting

### Issue: WebDriver not found
**Solution:** WebDriverManager handles this automatically. Ensure internet connection for first run.

### Issue: Tests failing due to timeouts
**Solution:** Increase wait times in `config.properties`:
```properties
explicit.wait=20
page.load.timeout=45
```

### Issue: Element not clickable
**Solution:** Framework uses JavaScriptExecutor for reliable clicks. Check if element locators have changed.

### Issue: Screenshots not captured
**Solution:** Verify screenshot directory exists and application has write permissions.

---

## 📞 Support & Maintenance

**Team:** CTS Automation Team  
**Framework Version:** 1.0.0  
**Last Updated:** January 2026

---

## 🎯 Future Enhancements

- [ ] Cross-browser testing (Firefox, Edge, Safari)
- [ ] Parallel execution configuration
- [ ] Integration with CI/CD (Jenkins, GitHub Actions)
- [ ] API testing integration
- [ ] Database validation
- [ ] Excel data-driven testing
- [ ] Docker containerization
- [ ] Allure reporting integration

---

## 📜 License

Copyright © 2026 Cognizant Technology Solutions  
Internal use only - Proprietary framework

---

**Happy Testing! 🎉**
