# Interactive Canvas Studio Architecture

This document outlines the overall software architecture, design decisions, and object-oriented principles used throughout Interactive Canvas Studio. The application is designed to emphasize modularity, extensibility, and maintainability while providing an interactive desktop drawing environment built with JavaFX.

---

# System Architecture

Interactive Canvas Studio follows a lightweight **Model-View-Controller (MVC)** architecture to separate application state, user interaction, and graphical rendering.

## Model

The **PaintModel** manages the application's drawing state and serves as the single source of truth for all drawable objects on the canvas.

Rather than storing separate collections for each shape type, the model maintains a single collection of abstract `Shape` objects. This allows every drawable object to be managed uniformly while simplifying rendering, persistence, and future feature development.

The model remains independent of the graphical user interface, enabling future enhancements without introducing dependencies on presentation logic.

---

## View

The graphical user interface is implemented using JavaFX.

The primary window coordinates several specialized view components, each responsible for a specific aspect of the user interface.

* **PaintPanel** — Interactive drawing canvas responsible for rendering all drawable objects and processing drawing interactions.
* **ShapeChooserPanel** — Allows users to select the active drawing tool.
* **MenuBar** — Provides application-level operations such as file management and editing commands.
* **Colour and Thickness Controls** — Configure drawing properties used by newly created shapes.

Each component follows the Single Responsibility Principle, improving readability and maintainability.

---

## Controller

Rather than implementing a dedicated controller layer, user interaction is handled directly within the relevant view components.

For example, **PaintPanel** processes JavaFX mouse events (`MousePressed`, `MouseDragged`, and `MouseReleased`) and delegates drawing behavior to the currently selected drawing strategy.

This event-driven approach localizes interaction logic while keeping rendering responsibilities separated from application state.

Whenever the model changes, the canvas is repainted to ensure the rendered output remains synchronized with the underlying drawing state.

---

# Rendering Pipeline

Drawing operations follow the standard JavaFX event lifecycle:

1. The user selects a drawing tool.
2. Mouse events are captured by `PaintPanel`.
3. The active drawing strategy creates or updates a `Shape`.
4. The completed shape is stored in `PaintModel`.
5. The canvas repaints by iterating through every stored shape and invoking its `draw()` method.

This pipeline provides responsive rendering while maintaining a clear separation between user interaction, application state, and graphical output.

---

# Design Decisions

## Extensible Shape Hierarchy

All drawable objects inherit from a common abstract `Shape` base class.

Each concrete implementation (Circle, Rectangle, Square, Polyline, Squiggle, Wave, Oval, Triangle, etc.) encapsulates its own rendering and interaction behavior.

This architecture follows the **Open-Closed Principle**, allowing new drawing tools to be introduced with minimal modification to existing code.

---

## Centralized Rendering

Rendering responsibilities are intentionally centralized within `PaintPanel`.

Rather than maintaining separate rendering logic for each shape type, the panel iterates through every object stored in the model and delegates rendering polymorphically through each shape's `draw()` method.

This design reduces coupling and improves extensibility.

---

# Design Patterns

## Model-View-Controller (MVC)

Separates persistent application state, graphical presentation, and user interaction, improving modularity and maintainability.

---

## Strategy Pattern

Each drawing tool encapsulates its own behavior for interpreting mouse events and constructing drawable objects.

This allows additional drawing tools to be introduced without modifying existing interaction logic.

---

## Polymorphism

All drawable objects share a common abstract interface.

Rendering and interaction logic operate on abstract `Shape` references rather than concrete implementations, allowing the application to treat every drawable object uniformly.

---

## Composite Pattern

The model stores every drawable object inside a single collection of abstract `Shape` instances.

This simplifies rendering, serialization, editing operations, and future extensions while eliminating the need for shape-specific collections.

---

# Extensibility

The architecture was intentionally designed to support future enhancements, including:

* Shape selection and manipulation
* Layer management
* Keyboard shortcuts
* Exporting drawings to image formats
* Additional persistence formats
* Additional drawing tools
* Advanced editing operations

These features can generally be implemented by extending existing abstractions rather than modifying core application components, preserving the modular structure of the application.
