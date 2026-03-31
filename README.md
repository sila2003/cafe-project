 Cafe Management System

A simple yet structured Java console application that simulates a small cafe ordering system.


 Project Overview

This project demonstrates object-oriented programming concepts in Java by modeling a real-world cafe scenario.

The system allows:
- creating menu items
- managing customers
- building orders
- calculating totals
- comparing objects using `equals()`


 Classes
 MenuItem
Represents a product in the cafe.

- Fields: code, name, price, category
- Static field: product count
- Methods:
  - `toString()`
  - `equals()`
  - static product counter



CafeCustomer
Represents a customer.

- Fields: id, first name, last name, email
- Methods:
  - `toString()`
  - `equals()`
  - full data display


 Order
Represents a customer order.

- Fields:
  - order number (auto-generated)
  - customer
  - list of items (ArrayList)
  - payment status

- Methods:
  - add item
  - calculate total
  - count items
  - mark as paid
  - static order numbering


 Technologies Used

- Java
- OOP (Object-Oriented Programming)
- ArrayList
- Static fields & methods

## ▶️ How to Run

1. Open project in IntelliJ IDEA
2. Run `Main.java`
3. Check console output

 Example Output

- Total order value
- Number of items
- Product comparison (equals)
- Customer comparison
- Order summary before and after payment
Key Concepts Demonstrated

- Encapsulation
- Object relationships
- Static members
- Method overriding (`toString`, `equals`)
- Collections (ArrayList)



  Author
**sila2003**
