# Design Patterns

A pattern is a general reusable solution to a commonly occurring problem within a given context in software design. A design pattern isn't a finished design that can be transformed directly into code. It is a description or template for how to solve a problem that can be used in many different situations.

## Strategy Pattern

The Strategy Pattern is a behavioral design pattern that allows you to define a family of algorithms, encapsulate each one, and make them interchangeable. The Strategy Pattern lets the algorithm vary independently of clients that use it.

This pattern is useful in situations where you have a family of related algorithms that can be used interchangeably, and you want to avoid hard-coding the behavior into the client classes. By using the Strategy Pattern, you can easily add new behaviors or change existing ones without modifying the client classes.

The Strategy Pattern is also useful for promoting code reuse and reducing code duplication, as the behavior can be encapsulated in separate classes that can be reused across different client classes.

The Strategy Pattern relies on the principle of programming to an interface, not an implementation. This allows for greater flexibility and extensibility, as new behaviors can be added without modifying existing code.

### Design Principles

Design principles are **guidelines** that help developers create software that is maintainable, flexible, and scalable. They provide a set of best practices for designing software that is easy to understand, modify, and extend.

> Identify the approach of your app that vary and separate them from what stays the same. Encapsulate the code that varies, and use composition to delegate behavior to the object that represents the code that varies.

> Program to an interface, not an implementation. Interfaces allow you to define the behavior of a class without specifying how that behavior is implemented. This allows you to change the implementation of a class without changing the interface, which makes your code more flexible and easier to maintain.

> Favor composition over inheritance. Composition allows you to create complex objects by combining simpler objects, rather than creating a complex class hierarchy. This makes your code more flexible and easier to maintain, as you can change the behavior of an object by changing the objects it is composed of, rather than changing the class hierarchy.

## Observer Pattern

The Observer Pattern is a behavioral design pattern that allows you to define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically. The Observer Pattern is useful in situations where you have a subject that needs to notify multiple observers of changes in its state.

### Design Principles

Strive for loosely coupled designs between objects that interact. Loosely coupled designs allow for greater flexibility and extensibility, as changes to one object do not affect other objects that depend on it. This makes your code more maintainable and easier to modify over time.