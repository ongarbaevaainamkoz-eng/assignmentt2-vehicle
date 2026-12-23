# Vehicle Management System (Assignment 2)

## Project Overview

This project is a Java console application demonstrating Object-Oriented Programming (OOP) principles: abstraction, inheritance, method overriding, composition, and aggregation.

## Class Hierarchy

* `Vehicle` (abstract): holds common fields (`brand`, `year`, `driver`), constructor, abstract methods (`startEngine()`, `stopEngine()`), and concrete `displayInfo()`.
* `Car`, `Motorcycle`, `Truck`: subclasses extending `Vehicle`, calling `super(brand, year)`, and overriding engine/info methods.
* `Driver`: stores driver details (`name`, `licenseNumber`) and supports associating one driver with multiple vehicles (aggregation), while each vehicle holds a driver reference (composition).
* `Main`: initializes vehicles and drivers, stores them in a `Vehicle[]` array, and runs actions in a loop with null checks.

## Compile and Run

```bash
javac -d out src/*.java
java -cp out Main

```

## Screenshots
![Program Output](docs/screenshots/output.png)
## Reflection

Inheritance and abstraction avoided duplicating common vehicle data and allowed uniform processing in a `Vehicle[]` array, while method overriding let each vehicle start, stop, and describe itself differently.

Using `protected` fields simplified subclass access without exposing fields everywhere, whereas default (package-private) access is mainly useful within the same package and can become unclear if classes are split across packages later.
