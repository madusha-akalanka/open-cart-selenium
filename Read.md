# OpenCart Test Automation Project 🚀

A comprehensive test automation framework for the [OpenCart-Demo](https://tutorialsninja.com/demo/index.php?route=common/home) e-commerce platform. This project demonstrates automated UI testing using **Selenium WebDriver**, **TestNG**, and a **Data-Driven Testing (DDT)** approach.

## 🛠 Tech Stack
*   **Language:** Java
*   **Automation Tool:** Selenium WebDriver
*   **Test Runner:** TestNG
*   **Build Tool:** Maven
*   **Design Pattern:** Page Object Model (POM)
*   **Data Handling:** Apache POI (Excel) / JSON (for Data-Driven Testing)
*   **Reporting:** Extent Reports

## 🎯 Key Features
*   **Data-Driven Testing (DDT):** Utilizes external data sources (Excel/JSON) to run the same test with multiple sets of data, such as different user credentials for login.
*   **Page Object Model (POM):** Enhances code maintainability and reusability by separating page elements from test logic.
*   **Automated Workflows:** Covers critical user paths including:
    *   User Registration & Account Management
    *   Login/Logout Functionality
    *   Product Search and Filtering
    *   "Add to Cart" and Checkout processes
*   **Parallel Execution:** Configured via `testng.xml` to run tests concurrently for faster execution.

## 🏁 Getting Started

### Prerequisites
*   Java JDK (8 or higher)
*   Maven installed
*   IDE (IntelliJ IDEA or Eclipse)
*   WebDriver for your preferred browser (e.g., ChromeDriver)

### Installation & Setup
1.  **Clone the repository:**
    ```bash
    git clone https://github.com
    ```
2.  **Navigate to the project directory:**
    ```bash
    cd opencart-automation
    ```
3.  **Install dependencies:**
    ```bash
    mvn clean install
    ```

## 🚀 Running Tests
You can run the tests using either Maven or the TestNG suite file:

*   **Via Maven:**
    ```bash
    mvn test
    ```
*   **Via TestNG XML:** Right-click on `testng.xml` in your IDE and select **Run**.

