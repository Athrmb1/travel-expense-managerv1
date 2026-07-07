# Travel Budget Tracker

## Overview

Travel Budget Tracker is a Java console application that helps users manage their travel budget by creating trips, recording expenses, and calculating spending statistics. The application stores all trip and expense data in an Oracle Database using JDBC.

This project was built to practice Object-Oriented Programming (OOP), JDBC, Oracle Database integration, and clean project structure.

---

## Features

* Create a new trip
* Save trip information to Oracle Database
* Add multiple expenses for each trip
* Store expenses linked to the correct trip using `trip_id`
* Calculate:

  * Total Spent
  * Remaining Budget
  * Days Left
  * Daily Budget
* Display a trip summary after data entry

---

## Technologies Used

* Java
* JDBC (Java Database Connectivity)
* Oracle Database (Oracle XE)
* NetBeans IDE
* Object-Oriented Programming (OOP)

---

## Project Structure

```text
travelbudgettracker
│
├── app
│   └── Main.java
│
├── model
│   ├── Trip.java
│   ├── Expense.java
│   └── Category.java
│
├── dao
│   ├── TripDAO.java
│   └── ExpenseDAO.java
│
├── database
│   └── DatabaseConnection.java
│
└── service
    └── BudgetCalculator.java
```

---

## Database Design

The project uses two tables:

### Trips

Stores trip information including:

* Trip Name
* Destination
* Total Budget
* Start Date
* End Date

### Expenses

Stores expense information including:

* Amount
* Description
* Category
* Expense Date
* Trip ID (Foreign Key)

Relationship:

```
One Trip
    │
    └───────────────< Many Expenses
```

---

## How to Run

1. Clone this repository.
2. Open the project in NetBeans.
3. Create the required Oracle database tables.
4. Update the database credentials inside `DatabaseConnection.java`.
5. Run the application.

---

## Sample Output

```text
====================================
         TRAVEL BUDGET TRACKER
====================================

========== CREATE NEW TRIP ==========

Enter Trip Name: Vacation
Enter Destination: Kuwait
Enter Budget: 10000
Enter Start Date (yyyy-MM-dd): 2026-09-09
Enter End Date (yyyy-MM-dd): 2026-09-11

Trip saved successfully!
Trip ID: 26

========== EXPENSES ==========

How many expenses do you want to add? 2

--------------- Expense 1 ---------------
Amount: 500
Description: Hotel
Category: HOTEL
Date: 2026-09-09

Expense saved successfully!

--------------- Expense 2 ---------------
Amount: 200
Description: Shopping
Category: SHOPPING
Date: 2026-09-11

Expense saved successfully!

====================================
            TRIP SUMMARY
====================================

Total Spent       : 700.00
Remaining Budget  : 9300.00
Days Left         : 2
Daily Budget      : 4650.00

====================================
Thank you for using Travel Budget Tracker!
====================================
```

---

## Future Improvements

* Edit existing trips
* Delete trips and expenses
* Search trips by destination or date
* Generate reports
* Build a JavaFX graphical user interface (GUI)
* Export trip reports to PDF or Excel

---

## How to Run

1. Clone this repository.
2. Open the project in NetBeans.
3. Create the required Oracle database tables.
4. Open `DatabaseConnection.java` and update the following values with your own Oracle Database credentials:

```java
private static final String URL = "jdbc:oracle:thin:@//localhost:1521/XE";
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";
```

5. Run the application.