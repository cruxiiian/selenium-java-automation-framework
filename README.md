# Selenium Java Automation Framework

A self-directed data-driven UI automation framework built with Java, Maven,
Selenium WebDriver and TestNG, targeting the [SauceDemo](https://www.saucedemo.com)
demo e-commerce site.

## Tech stack
- Java 17
- Maven (dependency and build management)
- Selenium WebDriver 4
- TestNG (test runner, data providers)
- WebDriverManager (auto browser driver management)
- Jackson (JSON test data parsing)
- GitHub Actions (CI pipeline)

## Architecture
```
src/main/java/
  base/        BaseTest - browser setup/teardown, screenshot on failure
  pages/       Page Object Model classes (LoginPage, InventoryPage, CartPage, CheckoutPage)
  drivers/     DriverFactory - creates/configures WebDriver per browser
  utils/       ConfigReader, WaitUtils, ScreenshotUtils, TestDataReader
src/main/resources/
  config.properties   environment config (URL, browser, timeouts)
  testdata.json        test data used by data-driven tests
src/test/java/tests/
  LoginTest.java           positive, negative, and data-driven login tests
  CartCheckoutTest.java    add-to-cart and checkout regression tests
```

## Design principles
- **Page Object Model**: locators and page actions live in `pages/`, never inside test methods.
- **Config externalized**: no hardcoded URLs/timeouts - everything comes from `config.properties`.
- **Data-driven**: test data lives in `testdata.json`, not hardcoded in test code, using TestNG `@DataProvider`.
- **Reusable utilities**: explicit waits and screenshot-on-failure are shared helpers, not duplicated per test.
- **CI-ready**: GitHub Actions runs the full regression suite on every push/PR.

## Running locally
```bash
mvn clean test
```

## Regression coverage
- Valid login → inventory page loads
- Locked-out user → correct error shown
- Invalid login (data-driven, 3 data sets) → correct error per case
- Add to cart → cart badge updates
- Full checkout → order confirmation shown
- Checkout validation → missing postal code blocks checkout with error
