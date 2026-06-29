# Pharmacy Management System

## Overview
The Pharmacy Management System is a Java console application developed using Object-Oriented Programming (OOP) concepts. It manages customers, medicines, purchase transactions, and inventory while demonstrating custom exception handling.

## Features
- Customer Management
- Medicine Inventory Management
- Purchase Creation
- Purchase History
- Stock Validation
- Medicine Expiry Validation
- Custom Exception Handling

## Technologies Used
- Java
- Eclipse IDE
- Collections (ArrayList)
- Exception Handling
- OOP Concepts

## Project Structure
```
com.wipro.phms
│
├── entity
│   ├── Customer.java
│   ├── Medicine.java
│   └── Purchase.java
│
├── service
│   └── PharmacyService.java
│
├── util
│   ├── InvalidCustomerException.java
│   ├── MedicineNotAvailableException.java
│   └── PurchaseException.java
│
└── main
    └── Main.java
```

## Functionalities
- Register Customers
- Maintain Medicine Details
- Validate Customer Information
- Validate Medicine Availability and Expiry
- Create Purchase Transactions
- Update Medicine Stock
- Display Customer Purchase History

## Custom Exceptions
- InvalidCustomerException
- MedicineNotAvailableException
- PurchaseException

## Sample Output
```
Purchase Successful!

Purchase ID : P1
Total Amount : Rs.75.0

--- Purchase History ---

Purchase ID : P1
Medicine    : Paracetamol 650mg
Quantity    : 3
Total Amount: 75.0
```
