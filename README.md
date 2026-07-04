			Project Title : End-to-End Automation Framework for BlazeDemo Flight Booking Application
			
Application URL ==  https://blazedemo.com

 Project Overview :
	This project is an End-to-End Test Automation Framework developed for the BlazeDemo Flight Booking Application Using :
						- Java
						- Selenium WebDriver
						- TestNG
						- Maven
						- Page Object Model (POM)

The framework automates the complete flight booking workflow including:

		- Choose the departure and destination city
		- Flight search
		- Flight reservation
		- Passenger details entry (Using Data-driven testing using TestNG DataProvider)
		- Flight purchase confirmation

Tech Stack :

| Technology 	| Version |
|--------------|----------|
| Java | JDK 8+ |
| Selenium WebDriver | 4.38.0 |
| TestNG | 7.11.0 |
| Maven | Latest |
| Chrome Browser | Latest |
| IDE | Eclipse / IntelliJ |


		Project Structure:

(Maven framework)
BlazeDemo_Capstone/
│
├── src/test/java
│   ├── pages
│   │   ├── HomePage.java
│   │   ├── ReservePage.java
│   │   ├── PurchasePage.java
│   │   └── ConfirmationPage.java
│   │
│   ├── tests
│   │   └── FlightBookingTest.java
│   │
│   └── utils
│       └── BaseFunction.java
│
├── BlazeDemo.xml
├── pom.xml
└── README.md

 Maven Dependencies:

	xml
	<dependencies>
	<!-- Selenium -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.38.0</version>
    </dependency>

    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.11.0</version>
        <scope>test</scope>
    </dependency>
	</dependencies>

Framework Features :

- Page Object Model (POM) Design Pattern
- TestNG Framework Integration
- Data-Driven Testing
- Reusable Utility Functions
- Group Execution Support
- Maven Project Structure
- Browser Automation using Selenium
- Assertions using TestNG
- Organized Package Structure

Page Classes Description:

1)HomePage.java

Handles:
- Homepage validation
- Departure city selection
- Destination city selection
- Flight search functionality

---

2)ReservePage.java

Handles:
- Flight selection from available flights

---

3) PurchasePage.java

Handles:
- Passenger details entry
- Payment details entry
- Purchase flight action

---

4) ConfirmationPage.java

Handles:
- Confirmation page validation
- Title verification
- Booking confirmation message

---

 Test Scenarios Covered :

| Test Case ID | Description |
|--------------|-------------|
| TC_01 | Verify Home Page |
| TC_02 | Search Flights |
| TC_03 | Select Flight |
| TC_04 | Enter Passenger & Payment Details |
| TC_05 | Verify Booking Confirmation |

---

 Data-Driven Testing

Implemented using **TestNG DataProvider**.

******** Sample Test Data ****************************

```java
{
 {"Haritharani","Chennai Street 1","Chennai","TamilNadu","624587","Visa","548679426842","05","2030","Haritharani Vadivel"},

 {"Sathish","Bangalore Street 2","Bangalore","Karnataka","512369","American Express","1234567890123456","10","2050","Sathish Vengatraman"},

 {"Priya","Salem Street 1","Salem","TamilNadu","684522","Diner's Club","9876543210987654","09","2040","Priya Vengatajalam"}
}


 TestNG Groups Used:

| Group Name | Purpose |
|------------|---------|
| smoke | Basic validation |
| functional | Functional testing |
| Data-driven | Multiple data execution |
| confirm | Confirmation validation |

---

 How to Run the Project

i) Prerequisites

Ensure the following are installed:

- Java JDK 8+
- Maven
- Chrome Browser
- IDE (Eclipse / IntelliJ)

---

 Import Project:

1. Open Eclipse/IntelliJ
2. Import as Maven Project
3. Wait for Maven dependencies to download

---

To Run TestCase Using 3 Ways
	1)Run via IDE : Right-click on: Click TestNG Test
	2)CLI : Type==> mvn test ==> Hit Enter
	3)POM.xl file ==> Right-click ==> ogto run ==> Click Test Suite

```xml
<suite name="Suite">

    <test thread-count="5" name="Test">

        <groups>
            <run>
                <include name="smoke"/>
                <include name="functional"/>
                <include name="Data-driven"/>
                <include name="confirm"/>
            </run>
        </groups>

        <classes>
            <class name="tests.FlightBookingTest"/>
        </classes>

    </test>

</suite>
```

---

 Assertions Implemented

- Homepage display verification
- Confirmation page title validation
- Booking confirmation message validation

---

 Future Enhancements

- Add Extent Reports
- Add Screenshot Capture on Failure
- Add Log4j Logging
- Cross Browser Testing
- Jenkins CI/CD Integration
- Parallel Execution
- Excel Data-Driven Framework
- Headless Browser Execution

---
 Known Improvements

Current framework can be improved by:

- Replacing `Thread.sleep()` with Explicit Waits
- Using WebDriverManager
- Better exception handling
- Externalizing test data
- Adding reusable constants/configuration files

---

 Author

******* Haritharani

Automation Test Engineer  
Selenium | Java | TestNG | Maven

---
================= License=====================

This project is created for educational and learning purposes.

---