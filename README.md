# Vtiger CRM Automation Framework

## Overview
This project is a robust Test Automation Framework designed for **Vtiger CRM**. It is built using **Selenium WebDriver** with **Java** and follows the **Page Object Model (POM)** design pattern to ensure code reusability and maintainability.

The framework integrates various standard tools for testing, reporting, and data management, making it scalable for enterprise-level CRM testing.

## Features
- **Page Object Model (POM)**: Segregation of page objects and test scripts for better maintenance.
- **Data Driven Testing**: Uses **Apache POI** to read test data from Excel files.
- **Test Management**: Powered by **TestNG** for test execution, grouping, and parallel execution.
- **Reporting**: Integrated **ExtentReports** for detailed, interactive HTML test reports.
- **Utility Layers**:
  - `WebDriverUtility`: Wrapper methods for common WebDriver actions (handling drop-downs, popups, frames, waits).
  - `FileUtility`: Helpers for reading property files and JSON data.
  - `JavaUtility`: Common Java helper methods.

## Tech Stack
- **Language**: Java
- **Automation Tool**: Selenium WebDriver (v4.36.0)
- **Build Tool**: Maven
- **Test Runner**: TestNG (v7.11.0)
- **Reporting**: ExtentReports (v5.1.2)
- **Data Handling**: Apache POI (v5.4.1)

## Project Structure
```
src/
├── main/java/
│   ├── base_utility/       # Base setup and teardown for tests
│   ├── generic_utility/    # Reusable utilities (File, Java, WebDriver)
│   ├── listeners_utility/  # TestNG listeners for logging and reporting
│   └── object_repository/  # Page Object classes (Homepage, Loginpage, etc.)
├── test/java/
│   └── crm/vtiger/         # Test scripts/classes
```

## Prerequisites
Ensure you have the following installed:
1.  **Java Development Kit (JDK)** - version 11 or higher recommended.
2.  **Maven** - for build and dependency management.
3.  **IDE** - Eclipse, IntelliJ IDEA, or VS Code (with Java extensions).
4.  **Browser Drivers** - ChromeDriver/GeckoDriver (usually handled by Selenium Manager in v4.x+, but good to be aware of).

## Installation
1.  **Clone the repository**:
    ```bash
    git clone https://github.com/Komal390/vtiger-crm-framework-a13.git
    ```
2.  **Navigate to the project directory**:
    ```bash
    cd vtiger-crm-framework-a13
    ```
3.  **Install dependencies**:
    ```bash
    mvn clean install
    ```

## Usage
### Running Tests via Maven
To run all tests configured in the default suite:
```bash
mvn test
```

### Running from IDE
You can run individual test classes (e.g., in `src/test/java/crm/vtiger`) directly from your IDE by right-clicking and selecting **Run As > TestNG Test**.

## Contributing
1.  Fork the repository.
2.  Create your feature branch (`git checkout -b feature/AmazingFeature`).
3.  Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4.  Push to the branch (`git push origin feature/AmazingFeature`).
5.  Open a Pull Request.