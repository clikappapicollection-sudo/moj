# HMCTS Login Automation Framework

This is a sample **Java + Selenium WebDriver + TestNG** automation framework for testing login functionality using the **Page Object Model** design pattern.

The project includes a small local login web page under `src/test/resources/app/login.html`. This keeps the test stable and removes dependency on an external demo website.

## Technology Stack

- Java 17
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- SLF4J + Logback logging
- TestNG/Surefire reports

## What is covered

### Positive scenario

- User can log in with valid credentials.
- Success message is displayed.
- Logout button is visible after login.

### Negative scenarios

- Invalid username returns a clear error.
- Invalid password returns a clear error.
- Empty username returns a required-field error.
- Empty password returns a required-field error.

## Project Structure

```text
hmcts-login-automation-pom
├── pom.xml
├── testng.xml
├── README.md
├── src/test/java/uk/gov/hmcts/framework
│   ├── core
│   │   ├── BasePage.java
│   │   ├── BaseTest.java
│   │   ├── ConfigReader.java
│   │   ├── DriverFactory.java
│   │   ├── DriverManager.java
│   │   ├── ScreenshotUtil.java
│   │   └── TestListener.java
│   ├── pages
│   │   ├── LoginPage.java
│   │   └── SecureAreaPage.java
│   ├── testdata
│   │   └── LoginTestData.java
│   └── tests
│       └── LoginTests.java
└── src/test/resources
    ├── app/login.html
    ├── config.properties
    └── logback-test.xml
```

## Setup Instructions

### Prerequisites

Install the following:

- Java 17 or above
- Maven 3.8 or above
- Chrome browser

You do not need to manually download ChromeDriver because WebDriverManager manages the driver automatically.

## How to run the tests

From the project root, run:

```bash
mvn clean test
```

Run in visible browser mode:

```bash
mvn clean test -Dheadless=false
```

Run with another supported browser:

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
```

## Test credentials

The default test credentials are stored in `src/test/resources/config.properties`:

```properties
validUsername=admin@example.com
validPassword=Password123!
```

## Reports and logs

After running the tests, reports are available in:

```text
target/surefire-reports/
```

Execution logs are written to:

```text
logs/test-execution.log
```

If a test fails, a screenshot is saved to:

```text
screenshots/
```

## Design Choices

### Page Object Model

The test logic is separated from page interaction logic.

- `LoginPage` contains login page locators and actions.
- `SecureAreaPage` contains successful login page locators and actions.
- `LoginTests` contains the actual assertions and test flow.

This makes the framework easier to maintain. If a locator changes, only the page class needs to be updated, not the tests.

### BasePage

`BasePage` centralises common Selenium actions such as:

- wait for visibility
- wait for clickability
- type into a field
- click an element
- get element text

This avoids duplicated Selenium code across page classes.

### DriverFactory and DriverManager

`DriverFactory` creates browser-specific WebDriver instances.

`DriverManager` uses `ThreadLocal<WebDriver>`, which makes the framework easier to extend for parallel execution later.

### TestNG DataProvider

Negative login scenarios use a TestNG `DataProvider` so the same test method can run with different invalid data sets.

### Logging and reporting

SLF4J and Logback are used for readable execution logs.

TestNG and Maven Surefire generate test execution reports.

The listener captures screenshots automatically when a test fails.

## Test Data Setup and Teardown

The local web page contains known valid credentials for the purpose of this exercise.

Each test starts with a new browser session in `@BeforeMethod` and closes it in `@AfterMethod`, ensuring tests are isolated and repeatable.

## Version Control Notes

A `.gitignore` file is included to avoid committing generated files such as:

- `target/`
- `logs/`
- `screenshots/`
- IDE files

Suggested Git commands:

```bash
git init
git add .
git commit -m "Initial login automation framework using Selenium and TestNG"
```

## Improvements I would make with more time

- Add CI pipeline using GitHub Actions.
- Add Allure or ExtentReports for richer HTML reporting.
- Add cross-browser execution in parallel.
- Add accessibility checks for the login page.
- Add API setup/teardown if the login data came from a real backend.
- Add environment support for dev, test and staging URLs.
- Add Docker support for running tests in a consistent browser environment.
- Add retry logic only for known infrastructure issues, not for genuine assertion failures.
