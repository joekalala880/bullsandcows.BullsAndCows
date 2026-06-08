# Bulls and Cows Pedigree Database

## Overview

Bulls and Cows is a Java application developed for CSCI 160. The program reads cattle records from a text file and stores them in a database using object-oriented programming concepts.

The system allows users to search cattle records, print pedigrees, count offspring, and evaluate breeding information through a menu-driven interface.

## Features

- Load cattle data from external text files
- Store animal records using a HashMap database
- Support both Bull and Cow objects
- Print two-generation pedigrees
- Count male and female offspring
- Evaluate offspring information
- Menu-driven user interface
- Object-oriented design using inheritance and polymorphism

## Project Structure

### Animal
Base class containing common information:

- Registration Number
- Name
- Gender
- Birth Date
- Sire Registration Number
- Dam Registration Number
- Classification Score

### Bull

Extends Animal and includes:

- Proving information
- Bull classification scores

### Cow

Extends Animal and includes:

- Lactation records
- Cow classification scores

### Database

Responsible for:

- Reading cattle records from files
- Creating Bull and Cow objects
- Storing records in a HashMap
- Searching pedigrees
- Counting offspring

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Inheritance
- Polymorphism
- Collections Framework (HashMap, ArrayList)
- File I/O
- Exception Handling

## Sample Functions

### Print Pedigree

Displays an animal and its known ancestors.

### Count Offspring

Counts male and female offspring for a selected animal.

### Evaluate Offspring

Provides offspring statistics based on database records.

## Learning Outcomes

Through this project I gained experience with:

- Designing class hierarchies
- Implementing inheritance
- Reading structured data files
- Using HashMaps for efficient searching
- Exception handling
- Building menu-driven applications
- Working with real-world data relationships

## Author

Joel Kalala

Bachelor of Science in Computer Science  
University of Southern Maine
