# OO Design Patterns and Principles

A **design pattern** is a general reusable solution to a commonly occurring problem within a given context in software design. A design pattern isn't a finished design that can be transformed directly into code. It is a description or template for how to solve a problem that can be used in many different situations.

A **design principles** are **guidelines** that help developers create software that is maintainable, flexible, and scalable. They provide a set of best practices for designing software that is easy to understand, modify, and extend.

## OO Basics 

- **Encapsulation:** Encapsulation is the practice of hiding the internal details of an object and exposing only the necessary information to the outside world. This helps to reduce complexity and improve maintainability by preventing external code from directly accessing or modifying the internal state of an object.
- **Inheritance:** Inheritance is a mechanism that allows a class to inherit properties and behaviors from another class. This promotes code reuse and allows for the creation of more specialized classes that build upon existing functionality.
- **Polymorphism:** Polymorphism is the ability of an object to take on many forms. In object-oriented programming, this typically refers to the ability of a subclass to override methods of its superclass, allowing for different implementations of the same method to be used depending on the type of object being referenced.
- **Abstraction:** Abstraction is the process of simplifying complex systems by breaking them down into smaller, more manageable parts. In object-oriented programming, this often involves creating abstract classes or interfaces that define a common set of behaviors for a group of related objects.

## OO Principles 

OO Principles are the foundation of object-oriented programming and provide a framework for designing software that is modular, flexible, and maintainable. By following these principles, developers can create software that is easier to understand, modify, and extend over time.

> Identify the approach of your app that vary and separate them from what stays the same. Encapsulate the code that varies, and use composition to delegate behavior to the object that represents the code that varies.

> Program to an interface, not an implementation. Interfaces allow you to define the behavior of a class without specifying how that behavior is implemented. This allows you to change the implementation of a class without changing the interface, which makes your code more flexible and easier to maintain.

> Favor composition over inheritance. Composition allows you to create complex objects by combining simpler objects, rather than creating a complex class hierarchy. This makes your code more flexible and easier to maintain, as you can change the behavior of an object by changing the objects it is composed of, rather than changing the class hierarchy.
 
> Strive for loosely coupled designs between objects that interact. Loosely coupled designs allow for greater flexibility and extensibility, as changes to one object do not affect other objects that depend on it. This makes your code more maintainable and easier to modify over time. 

> **Open/Closed Principle:** Classes should be open for extension but closed for modification. This means that you should be able to add new functionality to a class without modifying its existing code. This promotes code reuse and reduces the risk of introducing bugs into existing code.

## Strategy Pattern

The Strategy Pattern is a behavioral design pattern that allows you to define a family of algorithms, encapsulate each one, and make them interchangeable. The Strategy Pattern lets the algorithm vary independently of clients that use it.

This pattern is useful in situations where you have a family of related algorithms that can be used interchangeably, and you want to avoid hard-coding the behavior into the client classes. By using the Strategy Pattern, you can easily add new behaviors or change existing ones without modifying the client classes.

The Strategy Pattern is also useful for promoting code reuse and reducing code duplication, as the behavior can be encapsulated in separate classes that can be reused across different client classes.

The Strategy Pattern relies on the principle of programming to an interface, not an implementation. This allows for greater flexibility and extensibility, as new behaviors can be added without modifying existing code.

## Observer Pattern

The Observer Pattern is a behavioral design pattern that allows you to define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically. The Observer Pattern is useful in situations where you have a subject that needs to notify multiple observers of changes in its state.

## Decorator Pattern

The Decorator Pattern attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality. 

It is a structural design pattern that allows you to add new functionality to existing objects without altering their structure. It is useful in situations where you want to extend the behavior of an object at runtime.