Assignment 1: Object-Oriented Student Management System
Project Overview
This project implements a console-based student and course management system in Java using object-oriented programming principles. It combines core Java fundamentals (variables, data types, loops, conditionals, and arrays) with classes, objects, constructors, encapsulation via private fields and getters/setters, and composition between Course and Student.

Class Descriptions
Student (src/Student.java): Stores private fields name, id, major, gpa, and credits. Initializes gpa = 0.0 and credits = 0 in the constructor, provides getters and setters with validation, and implements addCredits(int c), updateGPA(double newGPA), isHonors() (gpa >= 3.5), and toString().

Course (src/Course.java): Uses composition with a private Student[] students array along with courseName and instructor. Provides addStudent(Student s, int index) with bounds checking, courseAverageGPA(), highestCreditStudent(), and toString().

Main (src/Main.java): Creates and updates Student objects, adds them to a Course, and processes an array of five students using static methods getTopStudent(Student[] arr), countHonors(Student[] arr), and totalCredits(Student[] arr).

Compile and Run Instructions
Navigate to the src directory and run:javac *.java and then java Main

Screenshots
Reflection
Working on this assignment helped me practice organizing a Java program around classes, objects, and encapsulation instead of putting all logic in one place. Keeping fields private and checking inputs inside setters and methods like updateGPA, addCredits, and addStudent prevented invalid values and index errors.

The main challenge was handling array indices and null elements cleanly when computing averages, finding top students, and keeping commit history clear. Using composition in Course and separate helper methods in Main made the code easier to read and test.
