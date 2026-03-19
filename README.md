# Java Library Simulation System

**Author:** Nawaf 
**Course:** CSC 111 (Computer Programming - I), King Saud University

## Project Overview
This project is an Object-Oriented Programming (OOP) simulation of a university library management system. Developed in Java, it is designed to manage library members, track book borrowing and returning workflows, and calculate session revenues and user statistics.

## Key Features & OOP Concepts
* **Encapsulation & Data Hiding:** Implemented a robust `Member` class to strictly encapsulate user data (ID, name, borrowed counts) and prevent unauthorized direct access.
* **State Management:** Handled state changes for library members (e.g., verifying borrowing limits and adjusting return capacities dynamically).
* **Revenue & Statistics Tracking:** Built-in logic to simulate fee charges per borrowed book, updating total session revenues and individual user activity metrics.

## File Structure
* `Member.java`: The core class blueprint encapsulating all properties and behaviors of a library account holder.
* `LibrarySimulator.java`: The main execution program that simulates daily library operations and interacts with the `Member` objects.

## Technology Stack
* **Language:** Java
* **Paradigm:** Object-Oriented Programming (OOP)
