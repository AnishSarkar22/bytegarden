# Java Interfaces

- **Definition:** An interface is a reference type in Java that defines a contract of abstract behavior that classes must implement
- Key Characteristics:
  - Contains primarily abstract methods (no implementation details)
  - Provides pure abstraction
  - Enables polymorphism and loose coupling
  - Similar to an abstract class but with stricter constraints
- Syntax:
  - Declared using the `interface` keyword
  - Classes use `implements` keyword to implement interfaces
  - Can extend multiple interfaces using `extends` keyword
- Members:
  - Methods are implicitly public abstract
  - Properties are implicitly public static final
  - Can include default methods (with implementation) since Java 8
  - Can include private methods since Java 9
- Multiple Implementation:
  - A class can implement multiple interfaces
  - Provides alternative to multiple inheritance
  - Helps achieve polymorphic behavior
- Properties of fields/variables in Interface:
  - Must be constants (public static final)
  - Must be initialized at declaration
  - Cannot be modified after initialization
- Static Methods:
  - Loaded into memory at class loading time
  - Stored in Method Area
  - Can be called without object instantiation
  - Cannot be overridden by implementing classes
- See [this example](InterfacePractice.java) of interface

## Abstract Class v/s Interface

| Comparison Point          | Abstract Class                                                                                                     | Interface                                                                                                                             |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| **Definition**            | Cannot be instantiated; contains both abstract (without implementation) and concrete methods (with implementation) | Specifies a set of methods a class must implement; methods are abstract by default                                                    |
| **Implementation Method** | Can have both implemented and abstract methods                                                                     | Methods are abstract by default; Java 8 can have default and static methods                                                           |
| **Inheritance**           | A class can inherit from only one abstract class                                                                   | A class can implement multiple interfaces                                                                                             |
| **Access Modifiers**      | Methods and properties can have any access modifier (public, protected, private)                                   | Methods and properties are implicitly public                                                                                          |
| **Variables**             | Can have member variables (final, non-final, static, non-static)                                                   | Variables are implicitly public, static, and final (constants)                                                                        |
| **Keyword Used**          | The `abstract` keyword is used to declare abstract class                                                           | The `interface` keyword is used to declare interface                                                                                  |
| **Usage**                 | when you have a group of closely related classes that share common functionality and fields                        | when you want unrelated classes to be able to perform a specific action, regardless of their inheritance hierarchy                    |
| **Example**               | an `Animal` abstract class can have subclasses like `Cat` and `Dog` with shared fields like `age` and `name`       | an `AnimalStuff` interface with a `poop` method can be implemented by both `Animal` subclasses and other classes that are not animals |
