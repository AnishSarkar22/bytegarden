# Variables

> NOTE: Java’s pass-by-value approach is designed for simplicity and consistency. By always passing a copy (either of the value or the reference), Java avoids the complexities of pass-by-reference, which can lead to unexpected behaviors in some cases. **Java is not pass-by-reference**

## Variable Naming Rules

- Variable names are case-sensitive.
- Must begin with a letter (A-Z or a-z), dollar sign ($), or underscore (\_).
- Subsequent characters can be letters, digits (0-9), dollar signs, or underscores.
- Cannot be a reserved keyword.
- Should be meaningful and self-descriptive.
- Examples:

  ```java
  int age;
  double $salary;
  String _name;
  boolean isValid;
  ```

## Final Keyword

### Purpose of Final

- Create immutable values (constants)
- Prevent method overriding in inheritance
- Stop class inheritance
- Ensure design integrity
- Enhance security in APIs
- To understand better, see [this code](StaticFinal.java)

### Characteristics of Final

- Must be initialized at declaration or in constructor
- Value cannot be changed after initialization
- Final classes cannot be extended
- Final methods cannot be overridden
- Compiler optimizes final code for better performance

### Usage for Final

1. **Variables:** Once assigned, their value cannot be changed

   ```java
   final double PI = 3.14;   // Constant
   final String NAME;        // Must initialize in constructor
   ```

2. **Methods:** Cannot be overridden by subclasses

   ```java
   final void display() { }   // Cannot be overridden
   ```

3. **Classes:** Cannot be subclassed

   ```java
   final class Secure { }  // Cannot be inherited
   ```

## Static Keyword

### Purpose of Static

- Declares members that belong to the class itself, not to instances
- Creates shared resources across all instances
- Enables utility functionality without object creation
- For example, static variables can be accessed by using `useColor(Color.BLACK)` instead of using `Color myColorBlack = new Color()`. To understand better, see [this code](StaticFinal.java)

### Characteristics of Static

- Belongs to class, not instances
- Can be accessed without object creation
- Memory efficient (single copy shared by all instances)
- Cannot access non-static members directly

### Usage for Static

1. **Variables:** Shared among all instances of a class

   ```java
   static int counter = 0;           // Shared across instances
   static final double PI = 3.14;    // Constant
   ```

2. **Methods:** Can be called without creating an instance of the class

   ```java
   static void utility() { }  // Called without instance
   ```

3. **Blocks:** Used for static initialization of a class

   ```java
   static {      // Runs when class loads
     // initialization code
   }
   ```

4. **Nested Class:** Classes that do not have a reference to an instance of the outer class

   ```java
   static class InnerHelper { }
   ```
