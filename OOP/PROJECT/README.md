# CHIK HOSPITAL - MASAKA - KIGALI

## Project Overview
This project is a simple Java hospital management example created to demonstrate the main beginner-level concepts we have learned in Java: Object-Oriented Programming (OOP), exceptions, and generics. The hospital project is based on a fictional hospital named CHIK Hospital, located in Masaka, Kigali. It is designed to be easy to understand, clean, and beginner-friendly.

The theme of the project is a small hospital system where we manage patients and hospital workers such as doctors and nurses. The program shows how real-life systems can be modeled using classes and objects.

---

## Project Structure

- [Person.java](Person.java) - Base class for people in the hospital
- [Patient.java](Patient.java) - Represents a patient in the hospital
- [Worker.java](Worker.java) - Represents a general hospital worker
- [Doctor.java](Doctor.java) - Doctor class, which inherits from Worker
- [Nurse.java](Nurse.java) - Nurse class, which inherits from Worker
- [MedicalDuties.java](MedicalDuties.java) - Interface that defines hospital duties
- [Hospital.java](Hospital.java) - Main program that runs the hospital system and demonstrates HARSHCODES
- [HospitalRecords.java](HospitalRecords.java) - Generic class used to store hospital records and demonstrates ERASURES
- [HospitalExceptionDemo.java](HospitalExceptionDemo.java) - Demonstrates Java exception handling

---

## HARSHCODES and ERASURES in this Project

### HARSHCODES
HARSHCODES means hardcoded values. These are values that are written directly into the program instead of being loaded from a file, database, or user input.

In our hospital project, we used hardcoded values in [Hospital.java](Hospital.java). For example:
- hospital name: "CHIK HOSPITAL"
- location: "Masaka, Kigali"
- maximum patients per day: 50
- emergency contact: "0788-000-000"

We put them as constants using `final` and `static` so the values are fixed and easy to find.

Why it matters:
- It helps beginners understand how constants are created.
- It shows how a program may store fixed settings directly in code.
- It is simple, but in real applications we usually prefer reading such values from configuration files or databases.

### ERASURES
ERASURES refers to Java type erasure. In Java, generics do not remain in memory at runtime. The compiler removes the generic type information, so `List<String>` and `List<Integer>` become the same runtime class.

We demonstrated this in [HospitalRecords.java](HospitalRecords.java). The program creates two generic versions:
- `HospitalRecords<String>`
- `HospitalRecords<Integer>`

At runtime, Java treats both as the same generic class because the type information is erased. This is why we cannot directly check the generic type at runtime in the usual way.

Why it matters:
- It explains how Java generics work behind the scenes.
- It helps us understand why runtime checks are different from compile-time checks.
- It is one of the most important ideas in Java generics.

---

## File-by-File Explanation

### 1. [Person.java](Person.java)
This file is the base class for the project. It represents a person in the hospital with basic information such as:
- name
- age
- id

It contains:
- private fields to protect data
- getter and setter methods
- a `showInfo()` method to print the information
- a `getRole()` method to tell what type of person it is

Why this file matters:
- It is the foundation of the project.
- It shows encapsulation because the fields are private and accessed by methods.
- It also shows the idea of a common parent for all hospital people.

Principle covered:
- Encapsulation

---

### 2. [Patient.java](Patient.java)
This class represents a patient. It inherits from the `Person` class and adds extra details such as symptoms.

It includes:
- a `symptoms` field
- getters and setters for symptoms
- `requestHelp()` method to show patient behavior
- `showInfo()` method to print patient details

Why this file matters:
- It shows inheritance because a patient is a type of person.
- It demonstrates encapsulation because patient details are controlled with private fields and methods.
- It is simple and easy to understand for beginners.

Principle covered:
- Inheritance
- Encapsulation

---

### 3. [Worker.java](Worker.java)
This class represents a hospital worker. It also extends `Person`, and it implements the `MedicalDuties` interface.

It contains:
- position field such as Doctor or Nurse
- `work()` methods
- overloaded method example `work(String task)`
- `attendPatient()` method

Why this file matters:
- It connects the general idea of a worker with the hospital system.
- It shows inheritance because a worker is a kind of person.
- It shows polymorphism because the same method name `work` is used in different forms.

Principle covered:
- Inheritance
- Polymorphism
- Encapsulation

---

### 4. [Doctor.java](Doctor.java)
This is a specialized worker class for doctors. It extends `Worker`.

It includes:
- a `specialty` field
- `attendPatient()` override for doctor-specific behavior
- overloaded method `attendPatient(Patient p, String diagnosis)`
- `work()` override to show doctor-specific work

Why this file matters:
- It demonstrates inheritance and polymorphism.
- It shows method overriding and method overloading.
- It models a real medical professional taking care of patients.

Principle covered:
- Inheritance
- Polymorphism

---

### 5. [Nurse.java](Nurse.java)
This class represents a nurse. It also extends `Worker` and adds a ward field.

It includes:
- ward information
- `attendPatient()` override
- `work()` override

Why this file matters:
- It shows that different workers can share a common structure but behave differently.
- This is a very clear example of polymorphism.

Principle covered:
- Inheritance
- Polymorphism

---

### 6. [MedicalDuties.java](MedicalDuties.java)
This is an interface. An interface describes what a class must do without telling the exact implementation.

It contains one method:
- `attendPatient(Patient p)`

Why this file matters:
- It shows abstraction in a beginner-friendly way.
- Different workers (Doctor and Nurse) implement it in different ways.
- It demonstrates how one rule can apply to many classes.

Principle covered:
- Abstraction

---

### 7. [Hospital.java](Hospital.java)
This is the main file. It runs the hospital system and demonstrates all major Java concepts together.

It does the following:
- creates a patient
- creates a doctor
- creates a nurse
- prints patient details
- calls methods from the different classes
- demonstrates object behavior through inheritance and polymorphism
- creates a generic record list using `HospitalRecords<T>`

Why this file matters:
- This is the main demonstration file that connects everything together.
- It shows how different classes work together in one program.
- It is the best place to see the project in action.

Principle covered:
- Encapsulation
- Inheritance
- Polymorphism
- Generics

---

### 8. [HospitalRecords.java](HospitalRecords.java)
This file demonstrates Java generics.

A generic class is a class that can work with many data types. Here, the class is defined as:
- `HospitalRecords<T>`

This means it can store any type of record, such as:
- `Person`
- `Patient`
- `Doctor`
- `Nurse`

It contains:
- an array of generic type `T`
- a constructor
- a `printAll()` method that prints all records

Why this file matters:
- It shows how generics help us write flexible and reusable code.
- It is a simple example that beginner students can understand.

Principle covered:
- Generics

---

### 9. [HospitalExceptionDemo.java](HospitalExceptionDemo.java)
This file demonstrates Java exception handling.

It contains examples of exceptions such as:
- invalid age
- empty patient name
- invalid array index

It uses:
- `try` block for risky code
- `catch` block for handling errors
- `throw` to create an exception manually

Why this file matters:
- It shows how to avoid program crashes when an error occurs.
- It helps beginners understand how Java responds to runtime errors.

Principle covered:
- Exception Handling

---

## OOP Principles Covered in the Project

### 1. Abstraction
Abstraction means hiding unnecessary details and showing only what matters.

Example in the project:
- [MedicalDuties.java](MedicalDuties.java) defines methods that workers must implement.
- The class does not need to show exactly how every worker performs their duty.

### 2. Encapsulation
Encapsulation means protecting data and allowing access through controlled methods.

Example in the project:
- in [Person.java](Person.java), fields are private.
- We use getter and setter methods to access them safely.

### 3. Inheritance
Inheritance means a child class gets properties and methods from its parent class.

Example in the project:
- `Patient` and `Worker` both inherit from `Person`.
- `Doctor` and `Nurse` inherit from `Worker`.

### 4. Polymorphism
Polymorphism means the same method or object can behave differently depending on the type.

Examples in the project:
- `Doctor` overrides `work()` from `Worker`
- `Worker` has overloaded methods `work()` and `work(String task)`
- a `Person` reference can hold different objects

### 5. Generics
Generics allow one class to work with different data types.

Example in the project:
- [HospitalRecords.java](HospitalRecords.java)

### 6. Exception Handling
Exceptions are errors or unexpected events that happen during running.

Example in the project:
- [HospitalExceptionDemo.java](HospitalExceptionDemo.java)

---

## How the Program Works
The program is based on a hospital system:
- A `Patient` is a person with symptoms.
- A `Worker` is a person who helps the hospital.
- A `Doctor` is a worker with a specialty.
- A `Nurse` is a worker assigned to a ward.

When the program runs, it creates a patient, doctor, and nurse, then shows their details and actions. It also demonstrates how Java handles errors and how generic records can store different object types.

---

## How to Compile and Run
Open the terminal in the project folder and type:

```bash
javac *.java
```

Then run the hospital program:

```bash
java Hospital
```

Run the exception example separately:

```bash
java HospitalExceptionDemo
```

---

## Conclusion
This project shows how Java can be used to model a real-life hospital using classes, objects, and important programming concepts. It is designed to be beginner-friendly while still covering core Java principles. Through this project, we learned how to use:
- classes and objects
- inheritance
- encapsulation
- polymorphism
- generics
- exception handling

The project is simple, clear, and suitable for a student assignment or classroom demonstration.
