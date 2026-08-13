# Interactive Canvas Studio

**Interactive JavaFX desktop drawing application featuring extensible drawing tools, object-oriented software architecture, and event-driven graphics rendering.**

---

## Overview

Interactive Canvas Studio is a desktop drawing application built with Java and JavaFX that enables users to create, edit, and manage graphical objects through an intuitive interactive canvas.

The application was developed using a modular object-oriented architecture that emphasizes extensibility, maintainability, and separation of concerns. By leveraging abstraction, polymorphism, and common design patterns, new drawing tools and functionality can be introduced with minimal modification to existing components.

---

## Features

* Interactive drawing canvas with real-time rendering
* Multiple drawing tools including:

  * Circle
  * Rectangle
  * Square
  * Triangle
  * Oval
  * Polyline
  * Squiggle
  * Wave
* Adjustable colours and stroke thickness
* Undo and redo functionality
* Copy, cut, and paste operations
* Save and load drawing sessions
* Light and dark display modes
* Modular architecture supporting future drawing tools

---

## Software Architecture

The application follows a lightweight **Model-View-Controller (MVC)** architecture.

* **Model** manages the application's drawing state.
* **View** renders the user interface using JavaFX.
* **Controller logic** is handled through event-driven interactions within the view components.

Drawable objects inherit from a common abstract `Shape` class, allowing every shape to be rendered and managed uniformly through polymorphism.

Additional architectural documentation can be found in:

```text
docs/architecture.md
```

---

## Design Patterns

The project incorporates several object-oriented design patterns:

* **Model-View-Controller (MVC)** for separation of concerns
* **Strategy Pattern** for encapsulating drawing behaviour
* **Composite Pattern** for managing drawable objects through a unified collection
* **Polymorphism** for uniform rendering and interaction across shape types

These patterns improve maintainability while making the application straightforward to extend.

---

## Technologies

* Java
* JavaFX
* Maven
* Object-Oriented Programming (OOP)
* Model-View-Controller (MVC Architecture)
* Event-Driven Programming
* Design Patterns
* Desktop Application Development

---

## Getting Started

### Prerequisites

* Java 22 (or compatible JDK)
* Maven

### Build

```bash
mvn clean compile
```

### Run

```bash
mvn javafx:run
```

---

## Key Engineering Concepts

This project showcases practical software engineering concepts including:

* Designing extensible object-oriented systems
* Building interactive desktop applications with JavaFX
* Event-driven programming
* Graphics rendering pipelines
* Software architecture and design patterns
* Modular software development
* File persistence and application state management

