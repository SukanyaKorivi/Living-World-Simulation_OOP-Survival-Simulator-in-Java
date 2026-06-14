
#  Living World Simulation (Java)

## Overview

Living World Simulation is a Java-based object-oriented programming project that simulates a simple world where humans must search for food and survive.

The world progresses through time using a tick-based simulation system. Humans become hungry over time, search for the nearest food source, move toward it, consume it, and eventually die if they cannot find enough food to survive.

This project was built to practice Object-Oriented Programming concepts through a realistic simulation rather than isolated examples.

---

## Features

###  Human System

* Name
* Hunger level
* Position in the world
* Alive/Dead state

###  Food System

* Food items have:

  * Name
  * Nutrition value
  * Position

###  Position System

* Uses (x, y) coordinates
* Supports movement
* Supports distance calculations

###  World Simulation

* Maintains humans and food items
* Updates the world every tick
* Handles movement, eating, starvation, and death

###  Survival Behavior

* Humans automatically search for the nearest food when hungry
* Move toward food
* Eat food when reached
* Starve if food is unavailable

---

## Project Structure

```text
World
├── Human
├── Food
└── Position
```

### World

Responsible for:

* Managing all entities
* Running simulation ticks
* Updating world state

### Human

Responsible for:

* Hunger management
* Movement
* Food consumption
* Survival

### Food

Responsible for:

* Providing nutrition
* Existing at a position in the world

### Position

Responsible for:

* Coordinate storage
* Distance calculations
* Movement operations

---

## OOP Concepts Used

### Classes and Objects

* World
* Human
* Food
* Position

### Encapsulation

Internal state is managed through methods and object behavior.

### Composition (HAS-A Relationships)

* Human HAS-A Position
* Food HAS-A Position
* World HAS-A Humans
* World HAS-A Foods

### Collections

Uses:

```java
ArrayList<Human>
ArrayList<Food>
```

to manage dynamic world data.

### Object Interaction

Objects collaborate with each other:

```text
World → Human
Human → Food
Human → Position
```

---

## Simulation Flow

```text
Tick Start
    ↓
Hunger Increases
    ↓
Human Searches For Food
    ↓
Moves Toward Nearest Food
    ↓
Consumes Food
    ↓
Survives
```

If food runs out:

```text
Food Depleted
    ↓
Hunger Continues Increasing
    ↓
Starvation
    ↓
Death
```

---

## Learning Outcomes

This project helped me practice:

* Object-Oriented Programming
* Problem Modeling
* Simulation Design
* Collections Framework
* State Management
* Coordinate-Based Movement
* Debugging
* System Design Thinking

---

## Future Improvements

Possible future enhancements:

* Entity inheritance hierarchy
* Polymorphism
* Interfaces
* Strategy Pattern
* Animal ecosystem
* Resource regeneration
* Statistics dashboard

---

## Technologies Used

* Java
* ArrayList
* Object-Oriented Programming Principles
* Console-Based Simulation

---

## Author

Name: Sukanya Korivi

email:korivisukanya02@gmail.com
