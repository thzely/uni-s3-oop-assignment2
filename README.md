# Computer Management System

A concise implementation of a computer system to demonstrate core Object-Oriented Programming (OOP) relationships.

## Features Implemented

* **Composition:** The `Computador` strictly owns its `PlacaMae` and `Processador`. They are instantiated directly within the computer's constructor.
* **Aggregation:** The `Computador` holds a list of `Periferico` objects (like mouse and keyboard). These can be connected or disconnected without destroying the peripheral objects themselves.
* **Encapsulation:** Component attributes are private, and data is accessed securely via Getters to generate system reports.
