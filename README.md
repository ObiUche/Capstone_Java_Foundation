## Employee Management System

A simple Java-based employee management system that demonstrates object-oriented programming concepts for managing departments and employees within an organization.
Project Structure

This project consists of three main Java classes:
1. Employee Class

    Purpose: Represents an individual employee in the organization

    Attributes:

        ID: Integer - Unique identifier for the employee

        name: String - Full name of the employee

        salary: double - Employee's salary

    Methods:

        Constructor to initialize employee data

        Getter and setter methods for all attributes

        toString() method for displaying employee information

2. Department Class

    Purpose: Manages a collection of employees within a department

    Attributes:

        name: String - Department name

        employees: ArrayList<Employee> - List of employees in the department

    Methods:

        Constructor to initialize department with name and employee list

        addEmployee() - Adds employees to the department

        averageSalary() - Calculates average salary of department employees

        totalSalary() - Calculates total salary expenditure for the department

        toString() - Displays department information and all employees

3. CaseStudy Class (Main Class)

    Purpose: Demonstrates the functionality of the system

    Features:

        Creates employee instances

        Creates department instances

        Adds employees to departments

        Displays department information

        Calculates and displays salary statistics

Example Usage

The main class demonstrates:

    Creating employees with ID, name, and salary

    Creating departments with specific names

    Adding employees to departments

    Displaying department details

    Calculating average and total salaries

Sample Output
text

Department{name=SWE, employees=[Employee{ID=333, name=Obinna Uche, salary=67000.0}, Employee{ID=123, name=James Author, salary=25000.0}]}
46000.0
£92000.0

Requirements

    Java Development Kit (JDK) 8 or higher

    Any Java IDE (NetBeans, IntelliJ, Eclipse) or command line compiler

How to Run

    Compile all Java files:
    text

javac casestudy/*.java

Run the main class:
text

java casestudy.CaseStudy

Features

    Object-oriented design with encapsulation

    ArrayList for dynamic employee management

    Salary calculations and reporting

    Clean toString representations for easy debugging

This system provides a foundation for more complex HR management applications and demonstrates core Java programming concepts including classes, objects, collections, and basic arithmetic operations.
