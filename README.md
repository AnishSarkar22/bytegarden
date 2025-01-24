# Java Notes

[core concepts](core-concepts/sdf.java)

- [Java Notes](#java-notes)
  - [Java Virtual Machine (JVM)](#java-virtual-machine-jvm)
    - [Key Features of JVM](#key-features-of-jvm)
    - [JVM Architecture](#jvm-architecture)
    - [Memory Structure](#memory-structure)
  - [Data Types and Variables](#data-types-and-variables)
    - [Primitive Data Types](#primitive-data-types)
      - [2's Complement Process](#2s-complement-process)
    - [Reference Data Types](#reference-data-types)
      - [Binary Representation of Numbers](#binary-representation-of-numbers)
      - [ASCII Values](#ascii-values)
    - [Reading Different Data Types](#reading-different-data-types)
    - [Literals](#literals)
    - [Type Compatibility](#type-compatibility)
    - [Variable Naming Rules](#variable-naming-rules)
    - [Final Keyword](#final-keyword)
      - [Purpose of Final](#purpose-of-final)
      - [Characteristics of Final](#characteristics-of-final)
      - [Usage for Final](#usage-for-final)
    - [Static Keyword](#static-keyword)
      - [Purpose of Static](#purpose-of-static)
      - [Characteristics of Static](#characteristics-of-static)
      - [Usage for Static](#usage-for-static)
  - [Scanner Class](#scanner-class)
    - [Overview](#overview)
    - [Basic Usage](#basic-usage)
    - [Scanner with Decimal Points](#scanner-with-decimal-points)
  - [Input Methods](#input-methods)
    - [Numeric Input](#numeric-input)
    - [Text Input](#text-input)
    - [Validation Methods](#validation-methods)
    - [System References](#system-references)
    - [Command Line Arguments](#command-line-arguments)
  - [Package Management](#package-management)
    - [Key Points](#key-points)
    - [Modules](#modules)
  - [Operators and Expressions](#operators-and-expressions)
    - [Increment/Decrement Operators](#incrementdecrement-operators)
    - [Bitwise Operators](#bitwise-operators)
    - [Bit Manipulation Techniques](#bit-manipulation-techniques)
    - [Type Conversion](#type-conversion)
      - [Techniques](#techniques)
  - [Printing](#printing)
    - [Printing Methods](#printing-methods)
  - [Strings](#strings)
    - [Creating Strings](#creating-strings)
    - [Memory Management](#memory-management)
      - [String Constant Pool](#string-constant-pool)
      - [Heap Memory](#heap-memory)
    - [String Methods](#string-methods)
      - [Basic Methods](#basic-methods)
      - [Case Methods](#case-methods)
      - [Substring Methods](#substring-methods)
      - [Modification Methods](#modification-methods)
      - [Comparison Methods](#comparison-methods)
      - [Conversion Methods](#conversion-methods)
      - [Common Pitfalls](#common-pitfalls)
  - [Regular Expressions](#regular-expressions)
    - [Matching Symbols](#matching-symbols)
    - [Meta Characters](#meta-characters)
    - [Quantifiers](#quantifiers)
  - [Conditional Statements](#conditional-statements)
    - [If-Else](#if-else)
    - [Nested If](#nested-if)
    - [If-Else If Ladder](#if-else-if-ladder)
    - [Switch](#switch)
    - [Ternary](#ternary)
  - [Loops](#loops)
    - [For](#for)
    - [While](#while)
    - [Do-While](#do-while)
    - [For-Each (Enhanced For)](#for-each-enhanced-for)
  - [Arrays](#arrays)
    - [Memory Structure of Arrays](#memory-structure-of-arrays)
    - [One Dimensional](#one-dimensional)
      - [Initialization of 1D Arrays](#initialization-of-1d-arrays)
      - [Accessing elements (1D)](#accessing-elements-1d)
    - [Two Dimensional](#two-dimensional)
      - [Initialization of 2D Arrays](#initialization-of-2d-arrays)
      - [Accessing elements (2D)](#accessing-elements-2d)
    - [Jagged Arrays (Ragged Arrays)](#jagged-arrays-ragged-arrays)
  - [Methods](#methods)
    - [Method Structure](#method-structure)
    - [Types of Methods](#types-of-methods)
    - [Important Considerations for Return Types](#important-considerations-for-return-types)
    - [Common Pitfalls to Avoid](#common-pitfalls-to-avoid)
    - [Methods and Parameters](#methods-and-parameters)
      - [Method Invocation Terminology](#method-invocation-terminology)
      - [Parameter Types](#parameter-types)
      - [Parameter Passing](#parameter-passing)
    - [Method Overloading](#method-overloading)
      - [Rules for Overloading](#rules-for-overloading)
    - [Method Overriding](#method-overriding)
    - [Static Binding v/s Dynamic Binding](#static-binding-vs-dynamic-binding)
    - [Dynamic Method Dispatch (or run-time polymorphism)](#dynamic-method-dispatch-or-run-time-polymorphism)
  - [Variable Arguments (Varargs)](#variable-arguments-varargs)
    - [Rules](#rules)
    - [Advantages of Varargs](#advantages-of-varargs)
  - [Recursion](#recursion)
    - [Tradeoffs of Recursion](#tradeoffs-of-recursion)
  - [Object-Oriented Programming](#object-oriented-programming)
    - [Core Principles](#core-principles)
    - [Classes vs Objects](#classes-vs-objects)
      - [Objects](#objects)
      - [Class](#class)
      - [Memory Areas](#memory-areas)
    - [Message Passing](#message-passing)
    - [Object Identity](#object-identity)
      - [Identity vs Equality](#identity-vs-equality)
      - [Object References](#object-references)
      - [HashCode](#hashcode)
    - [Data Hiding](#data-hiding)
      - [Benefits of Data Hiding](#benefits-of-data-hiding)
      - [Getters](#getters)
      - [Setters](#setters)
      - [Benefits of Getters \& Setters](#benefits-of-getters--setters)
    - [Constructors](#constructors)
    - [this vs super](#this-vs-super)
    - [Polymorphism](#polymorphism)
    - [Abstraction](#abstraction)
      - [Abstract Data Types (ADT)](#abstract-data-types-adt)
      - [3 Types of ADT](#3-types-of-adt)
      - [Difference Between ADTs and UDTs](#difference-between-adts-and-udts)
      - [Abstract Classes](#abstract-classes)
      - [Abstract Methods](#abstract-methods)
      - [Concrete Class](#concrete-class)
    - [Relationships between Classes](#relationships-between-classes)
      - [Inheritance](#inheritance)
      - [Generalization](#generalization)
      - [Specialization](#specialization)
      - [Association](#association)
      - [Aggregation](#aggregation)
      - [Composition](#composition)
      - [Java Interfaces](#java-interfaces)
      - [Abstract Class v/s Interface](#abstract-class-vs-interface)
  - [Multithreading](#multithreading)
    - [Thread Basics](#thread-basics)
    - [Thread Lifecycle](#thread-lifecycle)
    - [Creating Threads](#creating-threads)
      - [Using Thread Class](#using-thread-class)
      - [Using Runnable Interface](#using-runnable-interface)
    - [Thread Methods](#thread-methods)
    - [Thread Synchronization](#thread-synchronization)
    - [Thread Pool](#thread-pool)
    - [Common Issues](#common-issues)
      - [Deadlock](#deadlock)
      - [Race Conditions](#race-conditions)
      - [Thread Safety](#thread-safety)
  - [Exception Handling](#exception-handling)
    - [JVM Exception Handling Mechanism](#jvm-exception-handling-mechanism)
    - [Java Exception Keywords](#java-exception-keywords)
  - [Collections Framework](#collections-framework)

---

## Java Virtual Machine (JVM)

- A virtual machine within your computer
- Responsible for executing Java bytecode
- Acts as an intermediary between bytecode and the hardware

### Key Features of JVM

- **Platform Independence**: JVM allows Java programs to be executed on any device or operating system (**WORA** - Write Once, Run Anywhere)
- **Memory Management**: JVM manages memory through a process called garbage collection, which automatically deletes unused objects
- **Security**: JVM provides a secure execution environment by verifying bytecode before execution

### JVM Architecture

- **Class Loader**: Loads **_class_** files into memory. Object of that class also loaded in heap area. Supports Reflection API ![class loader image](images/class-loader.png)
  - **Application Class Loader:** Loads user-written application classes
  - **Bootstrap Loader:** Loads Java SE classes (runtime classes)
  - **Extension Class Loader:** Loads runtime environment classes
  - **Verify:** Checks if bytecode is valid and secure
  - **Prepare:** Allocates memory for static variables (not stored in stack or heap)
  - **Resolve:** Handles actual linking process
- **Bytecode Verifier**: Ensures the loaded bytecode is valid and does not violate Java's security constraints
- **Interpreter**: Executes bytecode instructions directly
- **Just-In-Time (JIT) Compiler**: Converts bytecode into native machine code for better performance
- Image of JVM architecture:  
  ![JVM Architecture](images/jvm.png)

### Memory Structure

> NOTE: Everything in Java is inside classes

1. Method Area
   - Stores actual program methods (not entire classes)
   - Contains the bytecode loaded by ClassLoader
   - Includes String Pool for literals
2. Stack Memory
   - Stores: **Local variables**, **Method parameters**, **Reference variables**
   - Creates new frame for each method call
   - Pre-determined size (like pre-arranged seating)
   - Organized in "stack frames"
3. Heap Memory
   - Dynamic memory allocation area
   - Used for **object** creation (`new` keyword)
   - Managed by Garbage Collector (GC)
   - Memory allocated during runtime
4. Example:

```java
class First {
    public static void main(String[] args) {
        int x, y, z;           // Stack variables
        String str;            // Reference in Stack
        str = new String();    // Object in Heap
        // ... rest of the code
    }
}
```

## Data Types and Variables

> NOTE: Java’s pass-by-value approach is designed for simplicity and consistency. By always passing a copy (either of the value or the reference), Java avoids the complexities of pass-by-reference, which can lead to unexpected behaviors in some cases. **Java is not pass-by-reference**

### Primitive Data Types

- Pass-by-value (copy of value)
- `data-type.MAX_VALUE` & `data-type.MIN_VALUE` are used to find max and min values of data types
- It can be applied to Integer, Long, Short, Byte, Float, Double
- Cannot store `null` values
- **nibble** is group of four bits or half of a byte
- **Not modifiable Within Methods**
- Increasing order of size:

|   Type   |       Size        |                 Range                  |
| :------: | :---------------: | :------------------------------------: |
|  `byte`  |  8 bits (1 byte)  |              -128 to 127               |
|  `char`  | 16 bits (2 bytes) |           Unicode characters           |
| `short`  | 16 bits (2 bytes) |           -32,768 to 32,767            |
|  `int`   | 32 bits (4 bytes) |           -(2³¹) to (2³¹-1)            |
| `float`  | 32 bits (4 bytes) |     Approximately ±3.40282347E+38      |
|  `long`  | 64 bits (8 bytes) |           -(2⁶³) to (2⁶³-1)            |
| `double` | 64 bits (8 bytes) | Approximately ±1.7976931348623157E+308 |

#### 2's Complement Process

- Example: -5
- Take positive number (5): `00000101`
- Find 1's complement (invert all bits): `11111010`
- Add 1 to get 2's complement: `11111011`
- Result: `11111011` represents -5 in memory

### Reference Data Types

- Pass-by-value (copy of reference to the actual data)
- Can store `null` values
- Examples include: `String`, Arrays, Classes, Interfaces, Enums
- Passed by value, but the reference points to the same memory location, allowing **modifications within Methods** to reflect outside

#### Binary Representation of Numbers

- Method `Integer.toBinaryString(x)` converts an integer (only) to its binary string representation. For byte and short, must first convert to int
- Leading zeros are omitted in the output for positive numbers
- Negative numbers are stored using 2's complement representation

#### ASCII Values

- ASCII only needs 7 bits

  | Characters |   Range   |
  | :--------: | :-------: |
  |    A-Z     | 65 to 90  |
  |    a-z     | 97 to 122 |
  |    0-9     | 48 to 57  |

### Reading Different Data Types

```java
int number = sc.nextInt();      // Integer
float decimal = sc.nextFloat(); // Float
String word = sc.next();        // String (single word)
String line = sc.nextLine();    // String (full line)
```

### Literals

- Literals are constant values used in a program
- Every literal has a data type
- **Integer Literals**: `int a = 100;`
  - Used for `byte`, `short`, and `int` data types
  - For `long` literals, append `L` or `l` (e.g., 125L)
- **Floating-point Literals**: `float b = 10.5f;`
  - By default, `double` literals
  - For `float` literals, append `F` or `f` (e.g., 12.56F)
- **Character Literals**: `char c = 'A';`
- **String Literals**: `String s = "Hello";`
  - Not a primitive data type, but a class
  - Creates String objects
- **Boolean Literals**: `boolean flag = true;` (predefined literals)

### Type Compatibility

- Integer literals can be assigned to `byte`, `short`, and `int` variables if within range
- Long literals (`L` suffix) cannot be assigned to smaller integer types
- Double literals (default decimal numbers) cannot be assigned to `float` without explicit casting

### Variable Naming Rules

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

### Final Keyword

#### Purpose of Final

- Create immutable values (constants)
- Prevent method overriding in inheritance
- Stop class inheritance
- Ensure design integrity
- Enhance security in APIs
- To understand better, see [this code](introduction/StaticFinal.java)

#### Characteristics of Final

- Must be initialized at declaration or in constructor
- Value cannot be changed after initialization
- Final classes cannot be extended
- Final methods cannot be overridden
- Compiler optimizes final code for better performance

#### Usage for Final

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

### Static Keyword

#### Purpose of Static

- Declares members that belong to the class itself, not to instances
- Creates shared resources across all instances
- Enables utility functionality without object creation
- For example, static variables can be accessed by using `useColor(Color.BLACK)` instead of using `Color myColorBlack = new Color()`. To understand better, see [this code](introduction/StaticFinal.java)

#### Characteristics of Static

- Belongs to class, not instances
- Can be accessed without object creation
- Memory efficient (single copy shared by all instances)
- Cannot access non-static members directly

#### Usage for Static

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

## Scanner Class

### Overview

- Located in `java.util` package
- Introduced in Java version 5.0
- Functions as a logical "pipe" between input source and program

### Basic Usage

```java
import java.util.Scanner;
Scanner s = new Scanner(System.in);  // System.in represents keyboard input
```

### Scanner with Decimal Points

```java
Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
```

## Input Methods

### Numeric Input

- `nextInt()` - reads integer
- `nextFloat()` - reads float
- `nextDouble()` - reads double
- `nextByte()` - reads byte
- `nextShort()` - reads short
- `nextLong()` - reads long

### Text Input

- `next()` - reads single word
- `nextLine()` - reads full line
- `nextBoolean()` - reads boolean
- `next().charAt(int index)` - reads character at index

### Validation Methods

- `hasNextInt()` and similar methods
- Returns boolean (`true`/`false`)
- Useful for input validation before reading

### System References

- `System.in` - built-in object reference to keyboard
- `System.out` - built-in object reference to monitor/display

### Command Line Arguments

- Accessible through `args[]` in the program
- Reference: See [Command Line example](Introduction/CommandLine.java)

## Package Management

### Key Points

- `java.lang` package is automatically imported
- Packages group related classes
- Help distinguish between classes with same name

### Modules

- Configuration file: `module-info.java`
- Benefits:
  - True private access control
  - Runtime independence from JRE

## Operators and Expressions

> NOTE: Decresing order of precedence

|    Operator Types     |                   Examples                    | Associativity |
| :-------------------: | :-------------------------------------------: | :-----------: |
|         Unary         | ++, --, + (unary plus), - (unary minus), !, ~ | Right-to-left |
|      Arithmetic       |                \*, /, %, +, -                 | Left-to-right |
|         Shift         |                  <<, >>, >>>                  | Left-to-right |
|      Relational       |             <, <=, >, >=, ==, !=              | Left-to-right |
|        Bitwise        |                   &, \| , ^                   | Left-to-right |
|        Logical        |                  &&, \|\|, !                  | Left-to-right |
| Conditional (Ternary) |                      ? :                      | Right-to-left |
|      Assignment       |            =, +=, -=, \*=, /=, %=             | Right-to-left |

- **instanceof Operator:** Used to test if an object is an instance of a class (same precedence as of arithmetic)
- **String Concatenation Operator:** Used to join strings (same precedence as of relational)

### Increment/Decrement Operators

- **Pre (prefix):** `++x` or `--x` & **Post (postfix):** `x++` or `x--`
- Cannot perform on `boolean` type variables

### Bitwise Operators

|       Operator       | Symbol |              Description               |
| :------------------: | :----: | :------------------------------------: |
|         AND          |  `&`   | Both bits must be 1 for result to be 1 |
|          OR          |  `\|`  |      If any bit is 1, result is 1      |
|         XOR          |  `^`   |  Result is 1 if exactly one bit is 1   |
|         NOT          |  `~`   |            Inverts all bits            |
|      LEFT SHIFT      |  `<<`  |            Shifts bits left            |
|     RIGHT SHIFT      |  `>>`  |           Shifts bits right            |
| UNSIGNED RIGHT SHIFT | `>>>`  |   Shifts bits right (Java-specific)    |

### Bit Manipulation Techniques

- Merging (Using OR operation)
  1. Used to set (or marked) specific bits to 1
  2. Preserves existing 1s while adding new ones
- Masking (Using AND operation)
  1. Used to check if specific bits are set (or marked)
  2. Can check one or multiple bits at once

### Type Conversion

> RULE: Conversion from smaller data type to larger data type will be **implicit**. Whereas from a larger data type to a smaller one will be **explicit** cast.

#### Techniques

> Note: The terms "upcasting" and "downcasting" are also commonly used in OOP for class inheritance relationships, though the concept is similar

1. Widening (UPCASTING)

   - Process of storing smaller data type into larger data type without data loss
   - Happens automatically (implicit conversion)
   - Source data type ≤ Destination data type
   - Types must be compatible

   ```java
   // Valid Widening Examples
   byte -> short -> int -> long -> float -> double
   int num = 10;
   double d = num;    // Automatically widened

   char -> int -> long -> float -> double
   char ch = 'A';
   int n = ch;        // Automatically widened
   ```

2. Narrowing (DOWNCASTING)

   - Process of storing larger data type into smaller data type which lead to data loss
   - Must be done explicitly
   - Source data type > Destination data type

   ```java
   // Narrowing Examples (Explicit Conversion Required)
   double -> float -> long -> int -> short -> byte
   double d = 100.04;
   int n = (int)d;    // Explicit narrowing required

   // Float to Integer Example
   float f = 10.5f;
   int x = (int)f;    // Requires explicit cast
   ```

- Source is in right hand side, destination is on left hand side

|             | byte | short | int | long | float | double | char | boolean |
| :---------: | :--: | :---: | :-: | :--: | :---: | :----: | :--: | :-----: |
|  **byte**   |  ✓   |   ✓   |  ✓  |  ✓   |   ✓   |   ✓    |  ✗   |    ✗    |
|  **short**  |  ✗   |   ✓   |  ✓  |  ✓   |   ✓   |   ✓    |  ✗   |    ✗    |
|   **int**   |  ✗   |   ✗   |  ✓  |  ✓   |   ✓   |   ✓    |  ✗   |    ✗    |
|  **long**   |  ✗   |   ✗   |  ✗  |  ✓   |   ✓   |   ✓    |  ✗   |    ✗    |
|  **float**  |  ✗   |   ✗   |  ✗  |  ✗   |   ✓   |   ✓    |  ✗   |    ✗    |
| **double**  |  ✗   |   ✗   |  ✗  |  ✗   |   ✗   |   ✓    |  ✗   |    ✗    |
|  **char**   |  ✗   |   ✗   |  ✗  |  ✗   |   ✗   |   ✗    |  ✓   |    ✗    |
| **boolean** |  ✗   |   ✗   |  ✗  |  ✗   |   ✗   |   ✗    |  ✗   |    ✓    |

## Printing

- Java provides a built-in class called `System`. `System` has a statc object called `Out`. `Out` is an object of `PrintStream` class.
- The `println()` method is overloaded to support different data types. (No separate methods for byte and short as they are treated as int)

### Printing Methods

1. `print()` - prints without a new line
2. `println()` - prints and moves cursor to next line
3. `printf()` - similar to C language's printf
   - Takes two main arguments: Format string; Variable arguments (varargs)
   - See [more info about printf()](https://www.w3schools.com/java/ref_output_printf.asp)
4. `format()` - for formatted output (similar to `printf()`)
   - Returns a Formatter or String
   - More flexibility for creating formatted strings
5. See [print examples](Introduction/print.java)

## Strings

### Creating Strings

> NOTE: Strings are immutable in Java
> [example of creating strings of different types](Introduction/string.java)

1. Using String Literal (Simplest Method)
2. Using Constructors
   - From Character Array
   - From Byte Array
   - From String Literal with `new`

### Memory Management

- String variables are references that hold/point to string objects
- References store the address of objects (though Java doesn't expose addresses)
- Same literals are reused from String pool for memory efficiency

#### String Constant Pool

Java maintains a pool of string constants. When using string literals, objects are created in the pool. Identical literals reuse the same object in the pool.

#### Heap Memory

Using the `new` keyword creates objects in the heap. This can result in two objects:

- One in the heap (new object)
- One in the string constant pool (if the literal is new)
- String Literal version exists in String Pool

  ```java
  String str1 = "Java";  // Creates object in pool
  String str2 = "Java";  // Points to same object in pool i.e to "Java"
  String str3 = new String("Java");  // Creates new object in heap
  System.out.println(str1 == str2);  // true
  System.out.println(str1 == str3);  // false
  ```

### String Methods

#### Basic Methods

```java
length()              → int  // "Hello" → 5
charAt(i)             → char // "Hello".charAt(0) → 'H'
indexOf(String s)     → int  // "Hello".indexOf('e') → 1 (if not found then -1)
lastIndexOf(String s) → int  // "Hello".lastIndexOf('l') → 3 (if not found then -1)
```

#### Case Methods

```java
toLowerCase() → String  // "Hello" → "hello"
toUpperCase() → String  // "hello" → "HELLO"
```

#### Substring Methods

```java
substring(int start)     → String  // "Hello".substring(2) → "llo"
substring(int start,end) → String  // "Hello".substring(1,4) → "ell"
```

#### Modification Methods

```java
trim()                          → String  // "  Hi  ".trim() → "Hi"
replace(char old, char new)     → String  // "Hello".replace('l','w') → "Hewwo"
```

#### Comparison Methods

```java
equals(String str)           → boolean  // Case-sensitive comparison
equalsIgnoreCase(String str) → boolean  // "Hello".equalsIgnoreCase("hello") → true
startsWith(String prefix)    → boolean  // "Hello".startsWith("He") → true
endsWith(String suffix)      → boolean  // "Hello".endsWith("lo") → true
contains(CharSequence s)     → boolean  // "Hello".contains("el") → true
compareTo(String s)          → int      // "abc".compareTo("abc") → 0, "abc".compareTo("abd") → -1, "abc".compareTo("abb") → 1
```

#### Conversion Methods

```java
valueOf(int i)       → String  // String.valueOf(123) → "123"
valueOf(double d)    → String  // String.valueOf(123.45) → "123.45"
valueOf(boolean b)   → String  // String.valueOf(true) → "true"
valueOf(char c)      → String  // String.valueOf('c') → "c"
```

#### Common Pitfalls

- Use `equals()` not `==` for comparison
  - `equals()` - Compares string contents (for string comparison)
  - `==` Compares reference addresses (not for string comparison)
- Check for null before method calls
- String methods create new strings (immutable)

## Regular Expressions

- Regular expressions (regex) are used for defining patterns in strings. In Java, the `String` class provides the `matches()` method to check if a string matches a given pattern.

```java
str1.matches(regex) // Returns boolean (true/false)
```

### Matching Symbols

| Regular Expression |                 Description                 |
| :----------------: | :-----------------------------------------: |
|        `.`         |                Any Character                |
|      `[abc]`       |          Exactly one of a, b, or c          |
|    `[abc][vz]`     | Either a, b, or c followed by either v or z |
|    `[a-z][0-9]`    |          a to z followed by 0 to 9          |
|      `[^abc]`      |              Except a, b, or c              |
|     `[a-z1-7]`     |              a to z or 1 to 7               |
|       `A\|B`       |                   A or B                    |
|        `XZ`        |                 Exactly XZ                  |

### Meta Characters

- Always use double backslashes (`\\`) for meta characters in Java
- Single backslash is interpreted as Java string escape character

| Regular Expression |                   Description                   |
| :----------------: | :---------------------------------------------: |
|        `^`         |       Match at the beginning of a string        |
|        `$`         |         Match at the end of the string          |
|        `\d`        |                     Digits                      |
|        `\D`        |                   Not digits                    |
|        `\s`        |                      Space                      |
|        `\S`        |                    Not Space                    |
|        `\w`        |               Alphabets or digits               |
|        `\W`        | Neither alphabet not digit (special characters) |

### Quantifiers

- Quantifiers specify how many times a symbol or pattern can occur in a string
- Extend pattern matching from single characters to multiple characters

| Regular Expression |                     Description                     |
| :----------------: | :-------------------------------------------------: |
|        `*`         | 0 or more times (matches any number of occurrences) |
|        `+`         |     1 or more times (must appear at least once)     |
|        `?`         |      0 or 1 time (makes the element optional)       |
|       `{X}`        |                   Exactly X times                   |
|      `{X, Y}`      |           Between X & Y times (inclusive)           |
|       `{X,}`       |            At least X times (X or more)             |

## Conditional Statements

### If-Else

```java
if (condition) {
  // code executed if condition is true
} else {
  // code executed if condition is false
}
```

### Nested If

```java
if (condition1) {
    // Code to execute if condition1 is true
    if (condition2) {
        // Code to execute if condition2 is true
    } else {
        // Code to execute if condition2 is false
    }
} else {
    // Code to execute if condition1 is false
}
```

### If-Else If Ladder

```java
if (condition1) {
    // code block for condition1
} else if (condition2) {
    // code block for condition2
} else {
    // code block if none of the conditions are true
}
```

### Switch

```java
switch (expression) {
    case value1:
        // code block for value1
        break;
    case value2:
        // code block for value2
        break;
    // more cases...
    default:
        // code block if none of the cases match
}
```

### Ternary

```java
variable = (condition) ? valueIfTrue : valueIfFalse;
```

## Loops

### For

- Number of iterations is known beforehand

  ```java
  for (initialization; condition; increment/decrement) {
      // code block to be executed
  }
  ```

### While

- Pre-tested (condition checked first)

  ```java
  while (condition) {
      // code block to be executed
  }
  ```

### Do-While

- Post-tested loop (condition checked after execution)

  ```java
  do {
      // code block to be executed
  } while (condition);
  ```

### For-Each (Enhanced For)

- Can only traverse forward
- No access to indices

  ```java
  for (datatype variable : array) {
      // code block to be executed
  }
  ```

## Arrays

### Memory Structure of Arrays

- Array are objects which are always created in heap memory
- The reference variable (e.g., 'A') can be in stack or heap
- Total memory = size of array × size of data type
- Two-dimensional arrays are objects
- Can be regular (same column count) or **jagged** (different column counts)

### One Dimensional

#### Initialization of 1D Arrays

- Specifying Size (n is the size)

```java
int[] Arrayname = new int[n];

or

Arrayname = new int[n];
```

- Direct Initialization

```java
int[] Arrayname = {1, 2, 3, 4, 5};
System.out.println(Arrayname[2]); // prints 2
```

#### Accessing elements (1D)

- Array length: `Arrayname.length`
- For Loop

  ```java
  // Forward traversal
  for(int i = 0; i < Arrayname.length; i++) {
      System.out.println(A[i]);
  }

  // Reverse traversal
  for(int i = Arrayname.length-1; i >= 0; i--) {
      System.out.println(A[i]);
  }
  ```

- For-Each Loop

  ```java
  for(int x : Arrayname) {
      System.out.println(x);
  }
  ```

### Two Dimensional

- Structure: `reference -> array of references -> arrays of elements`

#### Initialization of 2D Arrays

- Specifying Size

```java
int[][] Arrayname = new int[3][4]; // Creates 3 rows, 4 columns

or

int Arrayname[][] = new int[3][4]; // Creates 3 rows, 4 columns
```

- Direct Initialization

```java
int[][] Arrayname = {
    {1, 2, 3, 4},
    {2, 4, 6, 8},
    {3, 5, 7, 9}
};
System.out.println(Arrayname[2]); // prints 2
```

- Split Declaration and Initialization

```java
int[][] Arrayname;         // Reference declaration
Arrayname = new int[3][4]; // Array creation
```

#### Accessing elements (2D)

- For Loop

```java
for(int i = 0; i < Arrayname.length; i++) {  // Rows
    for(int j = 0; j < A[0].length; j++) {   // Columns
        System.out.println(A[i][j]);
    }
    System.out.println("\n");    // New line after each row
}
```

- For-Each Loop

```java
for(int[] x : Arrayname) {  // x is reference to each row array
    for(int y : x) {        // y gets actual elements
        System.out.println(y);
    }
}
```

### Jagged Arrays (Ragged Arrays)

- Arrays where rows can have different lengths
- Each row can contain different number of elements
- Useful for optimizing memory when rows need different sizes

```java
int[][] A = new int[3][]; // Only create row references
A[0] = new int[2];        // First row has 2 elements
A[1] = new int[4];        // Second row has 4 elements
A[2] = new int[3];        // Third row has 3 elements
```

## Methods

- Methods are **members of classes** that provide functionality (behavior) for the class. They are the Java equivalent of functions in other programming languages, but with object-oriented principles applied.
- Early (Monolithic) programming involved writing programs as a single piece, making large codebases difficult to manage and limiting maintainability.
- **Benefits** in OOPS:
  - Functions in classes are called **methods**
  - Better organization for large-scale software
  - Enhanced maintainability

### Method Structure

![Method declaration](images/method.jpg)

- Method Header or Signature of a method
- **Access Specifier (modifier):** Controls where the method can be accessed from. Common access modifiers are (Least to Most Restrictive):
  - public: Accessible from any other class
  - protected: Accessible within its own package and by subclasses
  - (default): Accessible within the same package
  - private: Accessible only within the class it is defined

### Types of Methods

1. **Instance Methods (Non-Static):**
   1. Requires creating an object instance to be called
   2. Can access _both_ static and non-static members
   3. These methods can access and modify instance variables
   4. Associated with an _instance of a class_
2. **Static Methods:**
   1. using the `static` keyword
   2. Can _only_ directly access other static members
   3. Can be called without creating an object
   4. Belong to the _class_ itself rather than instances

```java
// example of methods
public class Calculator {
    // Instance method
    public int multiply(int a, int b) {
        return a * b;
    }

    // Static method
    public static int subtract(int a, int b) {
        return a - b;
    }
}
// Usage
public class Main {
    public static void main(String[] args) {
        // Calling static method
        int difference = Calculator.subtract(10, 4);

        // Calling instance method
        Calculator calc = new Calculator();
        int product = calc.multiply(4, 5);
    }
}
```

### Important Considerations for Return Types

1. Memory Management
   1. Returned objects remain in heap memory
   2. Garbage collector handles cleanup when no references remain
   3. Method local variables are destroyed after method execution
2. String Immutability
   1. Strings are immutable in Java
   2. String methods always return new String objects
   3. Original String objects are never modified
3. Return Type Rules
   1. Must match declared return type exactly
   2. Can return subtypes of declared return type
   3. Cannot return multiple values directly (use container objects or arrays)

### Common Pitfalls to Avoid

1. Returning References to Private Data

   ```java
   // BAD - exposes internal array
   private int[] data;
   public int[] getData() {
       return data;
   }

   // GOOD - returns copy
   public int[] getData() {
       return Arrays.copyOf(data, data.length);
   }
   ```

2. Null Returns
   1. Avoid returning **null** when possible
   2. Use empty collections instead of null for collections
   3. Consider using `Optional<T>` for potentially absent values
3. Parameter Modification
   1. Document any modifications to parameters
   2. Make defensive copies of mutable parameters if necessary

### Methods and Parameters

#### Method Invocation Terminology

- Calling Method (Caller): The method that invokes another method
- Called Method: The method being invoked
- Parameters/Arguments: Values passed between methods

#### Parameter Types

- **Formal Parameters:** Parameters declared in the method or a function definition (inside the called method). Syntax:

  ```java
  function_name(datatype variable_name)
  ```

- **Actual Parameters (Arguments):** Parameters passed in the method or function call (inside the calling method). Syntax:

  ```java
  func_name(variable name(s));
  ```

- **Input:** Parameters passed to the method (inside parenthesis of first line)
- **Output:** Return value from the method

#### Parameter Passing

- The contents of actual parameters are copied into formal parameters i.e formal parameters reference to the object that is created for actual parameters.
- For objects (reference types), the reference (memory address) is copied, so both variables **point to the same object**. Changes to the object through either variable affect both.
- For primitive types (e.g., integers, floats, booleans), the **actual value is copied**, so each variable holds its own copy. Changes to one variable do not affect the other.
- Java supports 2 types of paramenter passing techniques:
  1. Call-by-value
  2. Call-by-reference

### Method Overloading

- It is a feature in Java that allows you to define multiple methods with the _same name_ but with _different parameter lists_. This enables you to perform similar operations with different types or numbers of parameters. See [method overloading example](Methods/overloading.java)

#### Rules for Overloading

1. Methods must have the same name
2. Methods must have different parameter lists through either:
   1. Different data types of parameters
   2. Different number of parameters

### Method Overriding

> NOTE: Always use @Override annotation. Clearly indicates intention to override.

- Overriding means having two methods with the **same name and parameters**: one in the parent class and one in the child class. It allows the child class to provide a specific implementation for a method already defined in the parent class
- At runtime, the actual object type determines which overridden method is used, while the reference type determines the overloaded method at compile time
- **Polymorphism** applies to overriding, not to overloading
- Overriding is a _run-time concept (Dynamic Binding)_ while overloading is a _compile-time concept (Static Binding)_
- Overriding in Inheritance ([example](methods/OverridingInherit.java))
  - The overridden method in subclass has the same signature as the superclass method
- When a subclass inherits from a superclass:
  - It initially gets all methods from the superclass
  - If it overrides a method, the superclass version is "shadowed" or hidden
  - Only one version of the method can be active - the subclass version takes precedence

![Overriding v/s Overloading](images/overriding-overloading.png)

| Feature           | Method Overloading        | Method Overriding           |
| ----------------- | ------------------------- | --------------------------- |
| Timing            | Compile-time              | Run-time                    |
| Parameters        | Must be different         | Must be same                |
| Return Type       | Can be different          | Must be same (or covariant) |
| Scope             | Same class or inheritance | Only through inheritance    |
| Binding           | Static binding            | Dynamic binding             |
| Method Resolution | Based on parameter list   | Based on object type        |

### Static Binding v/s Dynamic Binding

| Aspect          | Static Binding                 | Dynamic Binding                                    |
| --------------- | ------------------------------ | -------------------------------------------------- |
| Resolution Time | Compile-time                   | Run-time                                           |
| Method Type     | Final, static, private methods | Virtual/overridden methods                         |
| Performance     | Faster                         | Relatively slower                                  |
| Polymorphism    | Method overloading             | Method overriding                                  |
| Example         | `Math.max(10, 20)`             | `animal.makeSound()` where animal could be Dog/Cat |
| Type Checking   | Based on reference type        | Based on object type                               |
| Memory          | Less memory                    | More memory (virtual table)                        |
| Also Known As   | Early binding                  | Late binding                                       |

### Dynamic Method Dispatch (or run-time polymorphism)

- **Definition:** When a superclass reference holds a subclass object and an overridden method is called
- **Definition:** A runtime mechanism where Java determines which method implementation to call based on the actual object type rather than the reference type
- **Key Rule:** Method call is determined by the actual _object type_, not the reference type
- When a subclass overrides a method from its superclass, the overridden method in the subclass is executed when called on an instance of the subclass, even if the reference to the object is of the superclass type
- For example, the overridden method in superclass becomes hidden for subclass objects
- A superclass reference can have an object of subclass

```java
Superclass_name s = new Subclass_name();
```

- A subclass reference cannot have an object of superclass

```java
Subclass_name su = new Superclass_name();
```

## Variable Arguments (Varargs)

- Eliminates the need for method overloading when you want to handle different numbers of parameters of the same type
- Varargs parameter is treated as an **array internally**
- `...` converts multiple arguments into an array

```java
public static void printNumberOfArguments(int... numbers) {
    System.out.println(numbers.length);
}

// Usage examples: (prints length i.e no. of arguments passed)
// can pass either multiple arguments or an array directly
printNumberOfArguments();
printNumberOfArguments(1);
printNumberOfArguments(1, 2);
printNumberOfArguments(new int[] { 1, 2, 3, 4 });
```

### Rules

- Must be the last parameter in the method
- Only one varargs parameter allowed per method
- Can combine with regular parameters:

  ```java
  public void show(int required, int... optional) {
      // 'required' is mandatory
      // 'optional' can have 0 or more values
  }
  ```

### Advantages of Varargs

1. Flexibility

   - Handle varying numbers of parameters
   - No need for multiple overloaded methods

2. Clean Code

   - Reduces code duplication
   - More maintainable than multiple overloaded methods

3. Backward Compatibility
   - Works with existing array-based code
   - Seamless integration with legacy systems

## Recursion

- A recursive method is a method that calls itself
- It continues calling itself until a base condition is met
- Basic Structure:

  ```java
  void fun(int n) {
      if (n > 0) {  // base condition
          System.out.println(n);  // task
          fun(n - 1);            // recursive call
      }
  }
  ```

### Tradeoffs of Recursion

1. Memory Usage
   - Recursion uses more memory (stack space)
   - Each recursive call adds to the stack
2. Performance
   - Recursion may be slower due to function call overhead
   - Loops are generally more efficient

## Object-Oriented Programming

### Core Principles

1. Classes: Blueprint for creating objects that defines attributes and behaviors
2. Objects: Instances of a class that represent real-world entities
3. Abstraction: Hiding internal details and showing only required features
4. Encapsulation: Bundling all related components into a single unit
5. Inheritance (Specialization): Building upon existing features to create something new
6. Polymorphism (Generalization): Ability to treat different specific types as one general type

| **Aspect**      | **Generalization**                   | **Specialization**                         |
| --------------- | ------------------------------------ | ------------------------------------------ |
| **Approach**    | Bottom-Up                            | Top-Down                                   |
| **Purpose**     | Create a shared Superclass           | Create a more specific Subclass            |
| **Focus**       | Combining common features            | Adding new features                        |
| **Achieved by** | Abstract Classes, Interfaces         | Inheritance                                |
| **Result**      | General Superclass                   | Specialized Subclass                       |
| **Example**     | All vehicles stopping at a red light | Basic car → Luxury car with extra features |

### Classes vs Objects

#### Objects

An object is a fundamental concept in Object-Oriented Programming (OOP) that represents anything in the real world. Objects are defined by two main characteristics:

1. **_Properties_** (What it has)
   1. Represent attributes or characteristics
   2. Implemented as variables/data members
   3. Examples: Television- width, height, color, brand name, current channel, volume level
2. **_Behaviour_** (What it can do)
   1. Represent actions or operations
   2. Implemented as methods/functions
   3. Examples: Television- switch on/off, change channel, adjust volume
3. **_Identity_** (What makes it unique)
   1. Unique identification during object lifetime
   2. Distinguished from other objects
   3. See [Object Identity](#object-identity) for details

#### Class

A class is the blueprint or design from which objects are created. Key points about classes:

1. Class vs Object Relationship

   - Class = Design/Definition (logical)
   - Object = Real instance (physical)
   - Example analogies: Television- Circuit design → Actual TV

2. One-to-Many Relationship
   - One class can create multiple objects
   - All objects share the same design/structure
   - Each object can have different property values

```java
//class structure
class Television {
    // Properties (data members)
    int channel;    // current channel number
    int volume;     // current volume level

    // Behaviors (methods)
    public void changeChannel(int newChannel) {
        // implementation
    }

    public void changeVolume(int newVolume) {
        // implementation
    }
}

//object creation & usage
Television t = new Television();    // Create object
t.changeChannel(10);               // Call method
```

#### Memory Areas

1. Method Area

   - Contains class definitions
   - Stores methods and class information

2. Stack

   - Contains method variables
   - Stores references to objects
   - Example: 't' reference variable

3. Heap
   - Contains actual objects
   - Created when using 'new' keyword
   - Multiple objects can exist simultaneously
   - Each object has its own copy of properties

### Message Passing

- Communication mechanism between objects in OOP
- We mostly use **Queue** to implement communication between threads
- Objects communicate by sending messages (method calls)
- Fundamental to object collaboration
- Types of Message Passing
  1. Synchronous (Blocking)
     - Sender waits for response
     - Like method calls that return values
  2. Asynchronous (Nono-blocking)
     - Sender waits for response
     - Like method calls that return values

![Example of message passing](images/message-passing.png)

### Object Identity

Object identity in Java refers to the unique identification of an object during its lifetime. Each object in Java has a unique identity that distinguishes it from all other objects

#### Identity vs Equality

- **Identity (==)**: Tests if two references point to the exact same object in memory
- **Equality (.equals())**: Tests if two objects have the same content/state
- Example:

  ```java
  String s1 = new String("hello");
  String s2 = new String("hello");
  System.out.println(s1 == s2);        // false (different objects)
  System.out.println(s1.equals(s2));   // true (same content)
  ```

#### Object References

- References are variables that point to objects in memory
- Multiple references can point to the same object
- When no references point to an object, it becomes eligible for garbage collection
- Example:

  ```java
  Person p1 = new Person("John");
  Person p2 = p1;                // Both p1 and p2 point to same object
  p1 = null;                     // Object still accessible through p2
  p2 = null;                     // Object now eligible for garbage collection
  ```

#### HashCode

- Every object has a hashCode() method inherited from Object class
- Returns an integer value that represents the object's memory address
- Contract between equals() and hashCode():
  - If two objects are equal, they MUST have the same hashCode
  - If two objects have same hashCode, they MAY or MAY NOT be equal

### Data Hiding

It separates an object's internal implementation from its external interface. This concept is inspired by real-world engineering products.

#### Benefits of Data Hiding

- Simplicity: Makes products easier to use

  - Users don't need technical knowledge
  - Focus on operations rather than implementation

- Protection: Prevents direct manipulation of internal components

  - Reduces risk of damage
  - Ensures proper usage

- Abstraction: Separates what something does from how it does it
  - Users only need to know available operations
  - Implementation details are hidden

#### Getters

- Start with `get` (or `is` for boolean)
- Provide read-only access to fields
- e.g., `getLength()`

#### Setters

- Start with `set`
- Provide write access to fields
- e.g., `setLength()`

#### Benefits of Getters & Setters

1. Control field access (read-only/write-only)
2. Validate values
3. Encapsulate implementation details

### Constructors

- Special methods for object initialization
- Characteristics:

  - Same name as class
  - No return type
  - Can be overloaded
  - Use `this` keyword to reference current object

- A constructor is a special method that:
  - Is automatically called whenever an object is created
  - Initializes object properties during object creation
  - Has the same name as the class
  - Does not have a return type (not even void)
  - Is usually declared as public (can be private in special cases)
- Default Constructor
  - Every Java class has a default constructor provided by the compiler
  - It's automatically available if no constructor is explicitly defined
  - When you define your own constructor(s), the default constructor is removed
- Types of Constructors:
  1. Default
  2. Non-Parameterized/Parameterized
- Why Java Creates Default Constructor:
  1. Object Initialization
     - Ensures every object has basic initialization
     - Sets default values for fields
     - Allows object creation without parameters
  2. Default Values
     - numeric types (int, double, etc.) → 0
     - boolean → false
     - object references → null
  3. When Created
     - Only when no constructor is explicitly defined
     - Automatically inserted by compiler
     - Has no parameters and empty bodv
- Constructor Overloading
  - Multiple constructors can be defined in a class
  - Must have different parameter lists (since names are always the same)
  - Allows for flexible object creation
  - Similar to **method overloading**
- For example, see [this code](oops/constructors/CylinderTest.java)

### this vs super

- super is used to call the parent class with its properties

### Polymorphism

- "Poly" means many, "morphism" means forms. One name, different actions
- Achieved through two mechanisms:
  - Method Overloading (Compile-time Polymorphism)
  - Method Overriding (Runtime Polymorphism)

### Abstraction

**Abstraction:** "To represent the essential feature without representing the background details"

#### Abstract Data Types (ADT)

- Definition:
  - A mathematical model for data types
  - Defines a data type by its behavior from the user's perspective
  - A logical representation focusing on what operations are available
- Key Characteristics:
  - Defines operations that can be performed (the "what")
  - Hides implementation details (the "how")
  - Provides implementation-independent view
  - Abstracts internal data organization
  - Specifies behavior without specifying mechanism
- Relationship with Data Structures:
  - Data structures are concrete implementations of ADTs
  - Same ADT can have multiple data structure implementations
  - ADT focuses on abstract properties, data structures focus on concrete representation
- Encapsulation:
  - Separates specification from implementation
  - Hides internal complexity
  - Enables modularity in program design
  - Allows implementation changes without affecting user code
- Example:
  - List ADT defines operations like insert, delete, search
  - Can be implemented as Array List or Linked List
  - Stack ADT defines push, pop operations
  - Queue ADT defines enqueue, dequeue operations
- **_Advantages:_**

  - **Abstraction:** Users only see essential operations
  - **Conceptualization:** Better models real-world scenarios
  - **Robust:** Effective error handling
  - **Independence:** Works with multiple data structures
  - **Information Hiding:** Controls data access

- **_Disadvantages:_**

  - **Overhead:** Extra memory and processing costs
  - **Complexity:** Harder to implement large structures
  - **Learning Curve:** Takes time to master
  - **Cost:** Needs extra development resources
  - **Limited Flexibility:** May not fit all use cases

- ADT:  
  ![ADT](images/adt.png)

- The list of ADT Functions is given below:  
  ![Functions of ADT](images/list-function-adt.png)

#### 3 Types of ADT

- **List ADT:** The data is generally stored in key sequence in a list which has a head structure consisting of _count_, _pointers_ and _address_ of compare function needed to compare the data in the list. The data node contains the pointer to a data structure and a self-referential pointer which points to the next node in the list. Operations: `get()`, `insert()`, `remove()`, `removeAt()`, `replace()`, `size()`, `isEmpty()`, `isFull()`  
  ![List ADT](images/list-adt.png)

- **Stack ADT:** In Stack ADT Implementation instead of data being stored in each node, the pointer to data is stored. The program allocates memory for the _data_ and _address_ is passed to the stack ADT. The head node and the data nodes are encapsulated in the ADT. The calling function can only see the pointer to the stack. Operations: `push()`, `pop()`, `peek()`, `size()`, `isEmpty()`, `isFull()`

  ![Stack ADT](images/stack-adt.png)

- **Queue ADT:** Each node contains a void pointer to the _data_ and the _link pointer_ to the next element in the queue. The program’s responsibility is to allocate memory for storing the data. Operations: `enqueue()`, `dequeue()`, `peek()`, `size()`, `isEmpty()`, `isFull()`

  ![Queue ADT](images/queue-adt.png)

#### Difference Between ADTs and UDTs

| Aspect                 | Abstract Data Types (ADTs)                                                   | User-Defined Data Types (UDTs)                                                       |
| ---------------------- | ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------ |
| Focus                  | Abstraction of data and operations                                           | Custom data types created by programmers                                             |
| Purpose                | Provides a high-level conceptual view of data structures and functionalities | Models specific data structures based on primitive types or other UDTs               |
| Implementation Details | Does not specify how operations are implemented or how data is structured    | Specifies how to create and organize data types to implement the structure           |
| Usage                  | Used to design and conceptualize data structures                             | Used to implement data structures that realize the abstract concepts defined by ADTs |
| Example                | List ADT, Stack ADT, Queue ADT                                               | Structures, classes, enumerations, records                                           |

#### Abstract Classes

- Declared using the `abstract` keyword before the class declaration
- Purpose of abstract class is only to achieve polymorphism and inheritance by other classes
- Cannot instantiate objects directly
- Can have abstract and non-abstract methods
- Can declare references of abstract class type
- Example: `public abstract class Shape { ... }`

- Declaration:
  - Declared using the `abstract` keyword before the class declaration
  - Example: `public abstract class Shape { ... }`
- Purpose:
  - Provides a base class with common functionality
  - Enables code reuse through inheritance
  - Achieves polymorphism
  - Defines a common interface for related classes
  - (The original point was incorrect - abstract classes serve more purposes than just polymorphism)
- Instantiation:
  - Cannot be instantiated directly
  - Can declare references of abstract class type
  - Must be extended by concrete classes to be used
- Methods:
  - Can have both abstract and non-abstract methods
  - Abstract methods must be declared with abstract keyword
  - Can provide default implementations for some methods
  - Concrete classes must implement all abstract methods
- Additional Features:
  - Can have constructors and instance initializers
  - Can have instance variables (fields)
  - Can have static methods and variables
  - Can have access modifiers for members
  - Can implement interfaces

#### Abstract Methods

- Methods without a body (implementation)
- Declared with abstract keyword
- End with semicolon instead of curly braces

```java
abstract void methodTwo();
```

- Can declare references of abstract class type:

```java
Test t;  // Allowed
```

- Cannot create objects of abstract class:

```java
Test t = new Test();  // Not allowed
```

- **Abstract Class Cannot Be Final:** Final prevents inheritance. Abstract classes are meant to be inherited. Therefore, abstract and final cannot be used together
- **Abstract Class Cannot Be Static:** Static classes are typically nested classes. Abstract classes cannot be declared static
- **Abstraction Function:** A function from an object's concrete representation to the abstract value it represents. ![Abstraction Function](images/abstraction-fn.png)

#### Concrete Class

- Regular classes without the `abstract` keyword
- Can instantiate objects
- Can have references
- Must implement all inherited abstract methods

### Relationships between Classes

- There are 2 types of relationship between classes
  1. Inheritance
     - Generalization (parent-child relationship, "is-a" relationship)
     - Specialization (child class inherits and adds specific features)
  2. Association
     - Basic Association (objects are independent but related)
     - Aggregation (whole-part relationship, parts can exist independently)
     - Composition (stronger whole-part relationship, parts cannot exist independently)
     - Qualified Association (association with a qualifier attribute)

#### Inheritance

- Inheritance is the process of acquiring features of an existing Class into a New Class
- "**is-a**" relationship
- A Class will have Properties and Method
- For Example, A cylinder can acquire all the properties of circle Plus it can have extra feature. Where we can write a class cylinder inheriting from class circle

#### Generalization

- Generalization is a form of _inheritance_ that starts with specific classes (subclasses) and groups common features into a more general class (superclass)
- In Generalization group of classes are referred with Super class with single name
- Generalization means **Bottom Up**
- In Generalization, a Super Class is made by grouping multiple Sub Classes
- Can use **Interfaces** or **Abstract Classes**. The primary focus of generalization is usually creating a superclass. Interfaces focus more on defining common methods that need to be implemented, while generalization focuses on combining shared attributes and behaviors in a superclass
- For example, if you have several classes like Dog, Cat, and Horse, they could all inherit from a more general class like Animal

#### Specialization

- Specialization (also a form of _inheritance_) is the reverse, where you start with a general superclass and create more specific subclasses by adding unique features or behaviors
- In Specialization a new Sub Class is Generated by borrowing the features of existing concrete class and adding new features to it
- Specialization means **Top Down**
- In specialization a new Class is derived from an existing Super Class
- For example, a Dog class could be a specialized version of a more general Animal class

#### Association

- Describes relationship between independent classes
- Classes can exist _independently_ of each other
- Represents how objects interact or communicate with each other
- **Qualified Association:** Uses a key to efficiently locate associated objects. The qualifier acts as a lookup key, typically implemented using a Map or Dictionary. For example, a Bank looking up accounts by account number
- Cardinality of Association:

  1. **Unidirectional:** _(One-way relationship)_. One class is aware but other is not. For eg, the Student class can be associated with the LibraryCard class, for the association where the student has a library card; a LibraryCard does not need to ‘know about’ a Student

     ```java
       class LibraryCard {
         private int cardNumber;
         private Date expiryDate;

       // LibraryCard doesn't know about Student
       }

       class Student {
         private String name;
         private LibraryCard card; // Student knows about LibraryCard

         public void issueCard(LibraryCard card) {
           this.card = card;
         }
       }
     ```

  2. **Bidirectional:** _(Two-way relationship)_. Classes are aware of each other and interact with one another. For eg, a Teacher class and a Classroom class may be associated bidirectionally; there would be a teacher assigned to a classroom, and a classroom would know to which teacher it is assigned

     ```java
     class Doctor {
         private String name;
         private List<Patient> patients;  // Doctor knows their patients

         public void addPatient(Patient patient) {
             if (patients == null) {
                 patients = new ArrayList<>();
             }
             patients.add(patient);
         }
     }

     class Patient {
         private String name;
         private Doctor doctor;  // Patient knows their doctor

         public void assignDoctor(Doctor doctor) {
             this.doctor = doctor;
             doctor.addPatient(this);
         }
     }
     ```

- [Example of Association](oops/relationships/BankAssociation.java). Also see this image for better understanding.  
  ![bank employee association](images/bank-employee-association.png)

- **Link:** Similar in concept but differ in their level of abstraction and context

| **Aspect**       | **Association**                         | **Link**                                            |
| ---------------- | --------------------------------------- | --------------------------------------------------- |
| **Level**        | Class-level relationship                | Object-level relationship                           |
| **Abstractness** | Conceptual relationship between classes | Concrete relationship between objects               |
| **Time**         | Exists in design (static relationship)  | Exists at runtime (dynamic relationship)            |
| **Example**      | Student is related to Course            | Alice (Student) is enrolled in Mathematics (Course) |

#### Aggregation

Key Points:

- Represents "**has-a**" relationship
- Special form of Association
- Container and contained objects can exist _independently_
- Weaker relationship (loosely coupled) compared to Composition
- Unidirectional in nature
- [Example of aggregation](oops/relationships/InstituteManagement.java)
  ![Aggregation is denoted by this](images/aggregation.png)

Characteristics:

1. Container object doesn't control lifetime of contained objects
2. Objects can exist independently
3. Contained objects can be shared among multiple containers
4. Represents a part-whole relationship

#### Composition

Key Points:

- Represents "**part-of**" relationship
- Strong relationship (tightly coupled). Strongest form of association
- Child (part) cannot exist without Parent (whole)
- Parts are _dependent_ on the whole
- Lifetime of parts are controlled by whole
- [Example of composition](oops/relationships/CompanyStructure.java)  
  ![Composition is denoted by this](images/composition.png)

- Characteristics:

  1. When parent is deleted, all child parts are deleted
  2. Child cannot belong to multiple parents
  3. Strong lifecycle dependency
  4. Denotes exclusive ownership

- Difference b/w Association, Aggregation & Composition

| Feature                   | Association                                        | Aggregation                                                       | Composition                                                  |
| ------------------------- | -------------------------------------------------- | ----------------------------------------------------------------- | ------------------------------------------------------------ |
| Definition                | General relationship between two classes           | A special form of association with a "has-a" relationship         | A stronger form of association with a "part-of" relationship |
| Dependency                | Classes are related but can exist independently    | Contained objects can exist independently of the container object | Contained objects cannot exist without the container object  |
| Lifecycle                 | Independent lifecycles                             | Independent lifecycles                                            | Dependent lifecycles                                         |
| Ownership                 | No ownership implied                               | Shared ownership                                                  | Exclusive ownership                                          |
| Strength                  | Weak                                               | Moderate                                                          | Strong                                                       |
| Cardinality               | One-to-one, one-to-many, many-to-one, many-to-many | One-to-one, one-to-many, many-to-one, many-to-many                | One-to-one, one-to-many                                      |
| Example                   | Teacher and Student                                | Library and Books                                                 | Car and Engine                                               |
| Representation            | Uses a direct reference                            | Uses a reference to the contained object(s)                       | Contains instances of the contained object(s)                |
| Illustrative Example Code | `java class Teacher { private Student student; }`  | `java class Library { private List<Book> books; }`                | `java class Car { private Engine engine; }`                  |

- This is a visual representation of association, aggregation, and composition  
  ![Visual representation of association, aggregation, composition](images/aac_difference.png)

#### Java Interfaces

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
- See [this example](oops/interfaces/InterfacePractice.java) of interface

#### Abstract Class v/s Interface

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

## Multithreading

### Thread Basics

- Multithreading allows concurrent execution of multiple parts of a program
- Each thread represents an independent path of execution
- Threads share the same memory space and resources

### Thread Lifecycle

1. **New:** Thread is created but not yet started
2. **Runnable:** Thread is ready for execution and scheduled
3. **Running:** Thread is currently executing
4. **Blocked/Waiting:** Thread is temporarily inactive (waiting for I/O or another thread)
5. **Terminated:** Thread has completed its execution

### Creating Threads

#### Using Thread Class

```java
class MyThread extends Thread {
    public void run() {
        // Code to be executed in thread
    }
}

// Usage
MyThread thread = new MyThread();
thread.start();
```

#### Using Runnable Interface

```java
class MyRunnable implements Runnable {
    public void run() {
        // Code to be executed in thread
    }
}

// Usage
Thread thread = new Thread(new MyRunnable());
thread.start();
```

### Thread Methods

1. `start()` - Begins thread execution
2. `sleep(long millis)` - Pauses thread for specified milliseconds
3. `join()` - Waits for thread to die
4. `yield()` - Suggests thread to pause and let others execute

### Thread Synchronization

- Prevents multiple threads from accessing shared resources simultaneously

1. Example using `synchronized` keyword:

   ```java
   synchronized void method() {
       // Only one thread can execute this at a time
   }

   // OR

   synchronized(object) {
       // Synchronized block
   }
   ```

2. Example using `Locks`:

   ```java
   import java.util.concurrent.locks.Lock;
   import java.util.concurrent.locks.ReentrantLock;

   class Counter {
       private Lock lock = new ReentrantLock();
       private int count = 0;

       void increment() {
           lock.lock();
           try {
               count++;
           } finally {
               lock.unlock();
           }
       }
   }
   ```

3, Example using `wait()` and `notify()`:

   ```java
    class SharedResource {
      synchronized void consume() {
        while (/* condition */) {
            wait();
        }
        // Consume resource
        notify();
      }

      synchronized void produce() {
        // Produce resource
        notify();
      }
    }
  ```

### Thread Pool

- Manages and reuses threads
- Improves performance by reducing thread creation overhead
- Example

```java
ExecutorService executor = Executors.newFixedThreadPool(5);
executor.submit(new Task());
```

### Common Issues

#### Deadlock

- Deadlock occurs when two or more threads are blocked forever, waiting for each other
- Prevention:
  1. Lock ordering
  2. Timeout mechanisms
  3. Deadlock detection
- Example:

  ```java
  class DeadlockExample {
    private Object lock1 = new Object();
    private Object lock2 = new Object();
    
    void method1() {
        synchronized(lock1) {
            synchronized(lock2) {
                // Method code
            }
        }
    }
    
    void method2() {
        synchronized(lock2) {
            synchronized(lock1) {
                // Method code
            }
        }
    }
  }
  ```

- For another example, see [this code](threads/DeadlockExample.java)

#### Race Conditions

- Race conditions occur when multiple threads access shared resources simultaneously
- Prevention:
  1. Synchronization
  2. Atomic operations
  3. Thread-safe collections
- Example:

  ```java
  class UnsafeCounter {
    private int count = 0;
    
    // This method is not thread-safe
    void increment() {
        count++; // This is not an atomic operation
    }
  }
  ```

#### Thread Safety

Strategies of achieving thread safety:

1. Synchronization

      ```java
      class ThreadSafeCounter {
        private volatile int count = 0;
    
        synchronized void increment() {
          count++;
        }
      } 
      ```

2. Using Atomic Classes

      ```java
      import java.util.concurrent.atomic.AtomicInteger;

      class ThreadSafeCounter {
        private AtomicInteger count = new AtomicInteger(0);
    
        void increment() {
          count.incrementAndGet();
        }
      }
      ```

3. Using Thread-Safe Collections

      ```java
      import java.util.concurrent.ConcurrentHashMap;
      import java.util.concurrent.CopyOnWriteArrayList;

      ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
      CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
      ```

## Exception Handling

- Exception is an unwanted or unexpected event, which occurs during the execution of a program, i.e. at run time, that disrupts the normal flow of the program’s instructions. Exceptions can be caught and handled by the program
- When an exception occurs within a method, it creates an object - **exception object**. It contains information about the exception, such as the name and description of the exception and the state of the program when the exception occurred
- Error v/s Exception
  - **Error:** An Error indicates a serious problem that a reasonable application should not try to catch
  - **Exception:** Exception indicates conditions that a reasonable application might try to catch
- Types of exceptions  
  ![Types of exceptions](images/exception-types.png)

1. Checked Exceptions:
   1. **IOException:** An exception is thrown when an input/output operation fails, such as when reading from or writing to a file
   2. **SQLException:** It is thrown when an error occurs while accessing a database
   3. **ParseException:** Indicates a problem while parsing a string into another data type, such as parsing a date
   4. **ClassNotFoundException:** It is thrown when an application tries to load a class through its string name using methods like Class.forName(), but the class with the specified name cannot be found in the classpath
2. Unchecked Exceptions (Runtime Exceptions):
   1. **NullPointerException:** It is thrown when trying to access or call a method on an object reference that is null
   2. **ArrayIndexOutOfBoundsException:** It occurs when we try to access an array element with an invalid index
   3. **ArithmeticException:** It is thrown when an arithmetic operation fails, such as division by zero
   4. **IllegalArgumentException:** It indicates that a method has been passed an illegal or inappropriate argument
3. Errors:
   1. **OutOfMemoryError:** It occurs when the Java Virtual Machine (JVM) cannot allocate enough memory for the application
   2. **StackOverflowError:** It is thrown when the stack memory is exhausted due to excessive recursion
   3. **NoClassDefFoundError:** It indicates that the JVM cannot find the definition of a class that was available at compile-time

| Feature                  | Checked Exceptions                                                     | Unchecked Exceptions                                                |
| ------------------------ | ---------------------------------------------------------------------- | ------------------------------------------------------------------- |
| **Definition**           | Exceptions that are checked at compile-time                            | Exceptions that occur at runtime                                    |
| **Examples**             | `IOException`, `SQLException`, etc.                                    | `NullPointerException`, `ArithmeticException`, etc.                 |
| **Handling Requirement** | Must be handled using `try-catch` or declared using `throws`           | Not mandatory to handle or declare explicitly                       |
| **Compile-Time Check**   | Checked by the compiler                                                | Not checked by the compiler                                         |
| **Inheritance**          | Subclasses of `Exception` (excluding `RuntimeException`)               | Subclasses of `RuntimeException`                                    |
| **Use Case**             | Used for predictable but unavoidable conditions (e.g., file not found) | Used for programming errors (e.g., divide by zero, null references) |
| **Impact on Code**       | Forces the programmer to address the exception                         | Provides flexibility to handle errors only when necessary           |

### JVM Exception Handling Mechanism

- **Initial Exception Creation**: When an exception occurs within a method, the JVM creates an Exception Object containing three key pieces of information:

  - The exception's name and description
  - The current state of the program
  - The point where the exception occurred

- **Call Stack Formation**: The JVM maintains a Call Stack, which is an ordered list of all methods that were called leading up to the exception. This stack trace helps in tracking the exception's origin and propagation path

- **Search for Exception Handler**: The runtime system begins a systematic search through the call stack to locate an appropriate exception handler. This search process has specific characteristics:

  - Starts from the method where the exception occurred
  - Moves backwards through the call stack
  - Looks for handlers that match the specific exception type

- **Handler Matching Process**: When searching for an appropriate handler, the JVM checks for compatibility between the thrown exception type and the handler's capability. A match occurs when the handler can process the specific type of exception object that was thrown

- **Default Exception Handling**: If no appropriate handler is found after searching the entire call stack, the JVM activates its default exception handler, which:

  - Prints the exception information in a standardized format
  - Displays the complete stack trace
  - Terminates the program abnormally

- **Program Termination**: The final step in unhandled exceptions involves the JVM performing an abnormal program termination, ensuring that all resources are properly released and the program state is logged for debugging purposes
- Let us see the below picutre to understand the flow of the call stack:  
  ![call stack](images/call-stack.png)
- See [this example](oops/exceptions/ExceptionJvm.java) for better understanding

### Java Exception Keywords

- See [this example](oops/exceptions/AgeValidator.java) for better understanding

| **Keyword** | **Description**                                                                                                                                                                                                           |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **try**     | The "try" keyword is used to specify a block where we should place an exception code. It means we can't use the try block alone. The try block must be followed by either `catch` or `finally`                            |
| **catch**   | The "catch" block is used to handle the exception. It must be preceded by a `try` block, which means we can't use the `catch` block alone. It can be followed by a `finally` block later                                  |
| **finally** | The `finally` block is used to execute the necessary code of the program. It is executed whether an exception is handled or not                                                                                           |
| **throw**   | The `throw` keyword is used to throw an exception. Propagate _unchecked exception_                                                                                                                                        |
| **throws**  | The `throws` keyword is used to declare exceptions. It specifies that there may occur an exception in the method. It doesn't throw an exception. It is always used with a method signature. Propagate _checked exception_ |

## Collections Framework
