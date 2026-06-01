Automation Testing Framework for OrangeHRM Application
Project Overview

This project is a Selenium-based automation testing framework developed to automate end-to-end testing of the OrangeHRM web application. The framework is designed using the Page Object Model (POM) architecture to ensure maintainability, scalability, and reusability of test scripts.

The framework supports cross-browser execution, reporting, and CI/CD integration using Jenkins.

Features
Page Object Model (POM) design pattern implementation
Automation of key OrangeHRM modules such as Employee Management and User Management
Handling of dynamic web elements including dropdowns, toggles, and auto-suggestions
Fluent Wait and Explicit Wait for synchronization handling
Cross-browser execution support (Chrome, Firefox, Edge)
Jenkins integration for continuous execution
HTML/Extent report generation for test results
Externalized configuration using properties files
Tech Stack
Java
Selenium WebDriver
TestNG
Maven
Jenkins
Extent Reports
Log4j
Project Structure
OrangeHRMAutomationFramework
│
├── src/main/java
│   ├── pages
│   ├── utils
│   ├── config
│
├── src/test/java
│   ├── tests
│
├── testng.xml
├── pom.xml
├── config.properties
└── README.md
Framework Design
Page Object Model (POM)

Each page of the application is represented as a separate Java class containing web elements and corresponding actions.

Wait Strategy
FluentWait used for handling dynamic elements
Explicit waits used for synchronization
Avoids use of implicit waits to improve stability
Test Execution

Tests can be executed using:

mvn clean test

Or via TestNG XML file:

testng.xml
Jenkins Integration

The framework is integrated with Jenkins for continuous integration and execution.

Steps:
Configure Git repository in Jenkins job
Trigger build on code push
Execute Maven test command
Generate and publish HTML reports
Reporting

The framework generates detailed test execution reports using Extent Reports / HTML reports, including:

Test status (Pass/Fail)
Execution logs
Step-level details
Browser Support
Google Chrome
Mozilla Firefox
Microsoft Edge

Browser selection is controlled via configuration or runtime parameters.
