# Hostel Mess and Billing Management System

A small Java Swing desktop application for recording hostel students, marking meals, and calculating meal bills.

## Features

- Add students with unique IDs
- Record meals for known students
- Calculate bills from meals recorded
- Show a clear error for empty input, duplicate IDs, and unknown students
- Configure a per-meal rate in `BillingSystem` (defaults to 50)

## Requirements

- Java 8 or later

## Run

Compile the source files:

```sh
javac src/*.java
```

Launch the application:

```sh
java -cp src Main
```

Meal counts are held in memory and reset when the application closes. This version does not connect to MySQL or persist records.
