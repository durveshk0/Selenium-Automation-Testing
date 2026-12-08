# Selenium Automation Testing

A Selenium WebDriver and TestNG automation framework for validating major used-car workflows on [CarDekho](https://www.cardekho.com/). The project uses the Page Object Model pattern, Apache POI for Excel data-driven testing, and Extent Reports for HTML test reports.

## Automated Workflows

- Used-car navigation and city selection
- Price and brand filtering
- Sell-my-car registration workflow
- Used-car valuation with positive and negative test data
- EMI calculator interactions
- Nearby dealership search and enquiry form validation

## Tech Stack

- Java 17
- Maven
- Selenium WebDriver 4
- TestNG
- WebDriverManager
- Apache POI
- Extent Reports
- Eclipse IDE
- Chrome and Microsoft Edge

## Project Structure

```text
UsedCars/
├── pom.xml
├── mainng.xml
├── testng.xml
└── src/
    └── test/
        ├── java/
        │   ├── com/pages       # Page Object classes
        │   ├── com/parameter   # Excel and properties readers
        │   ├── com/setup       # WebDriver and report setup
        │   ├── com/test        # TestNG test classes
        │   └── com/utils       # Reporting and screenshot helpers
        └── resource/
            ├── Exceldata/
            └── PropertyData/
```

## Prerequisites

- JDK 17 or newer
- Maven 3.8 or newer
- Google Chrome or Microsoft Edge
- Internet access

## Configuration

Browser and application settings are read from:

```text
src/test/resource/PropertyData/data.properties
```

Example:

```properties
browser1=chrome
url=https://www.cardekho.com/
city=Mumbai
```

Supported browser values are `chrome` and `edge`.

## Installation

```powershell
git clone https://github.com/<your-username>/Selenium-Automation-Testing.git
cd Selenium-Automation-Testing
mvn clean compile
```

## Running the Tests

Run the main TestNG suite:

```powershell
mvn test -Dsurefire.suiteXmlFiles=mainng.xml
```

Run the AI search suite:

```powershell
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

Alternative, run a suite directly through Eclipse using TestNG.

## Reports and Screenshots

- Extent Reports: `target/ExtentReports/`
- Screenshots: `target/Screenshots/`
- TestNG output: `target/test-output/`

Generated reports and screenshots are excluded from Git because they can contain environment-specific output and change frequently.

## Test Design

The framework follows the Page Object Model:

- Test classes contain test scenarios and assertions.
- Page classes encapsulate locators and page interactions.
- `BaseTest` manages browser setup and teardown.
- Data providers and Apache POI supply test data.
- Extent Reports and screenshot utilities generate execution evidence.

## Author

Durvesh Kanade

## License

No license has been selected for this project yet.
