## Methods and Parameters

### Method Components

1. Modifiers
2. Return type or void
3. Method name
4. Parameter list
5. Method body

### Varargs (Variable-Length Arguments)

```java
public static void printNumberOfArguments(int... numbers) {
    System.out.println(numbers.length);
}

// Usage examples:
printNumberOfArguments(1);
printNumberOfArguments(1, 2);
printNumberOfArguments(new int[] { 1, 2 });
```

### Method Overloading

- Multiple methods can share the same name with different parameters
- Return type alone cannot distinguish overloaded methods

  ```java
  public static int abs(int a) {
      return (a < 0) ? -a : a;
  }

  public static float abs(float a) {
      return (a <= 0.0F) ? 0.0F - a : a;
  }
  ```

## Classes and Objects

### Fields

- Variables that store data
- Can have any type (primitive or class)
- Example:

  ```java
  class Patient {
      String name;
      int age;
      float height;
  }
  ```

### Constructors

- Special methods for object initialization
- Characteristics:
  - Same name as class
  - No return type
  - Can be overloaded
  - Use `this` keyword to reference current object

### Getters and Setters

#### Getters

- Start with `get` (or `is` for boolean)
- Provide read-only access to fields

#### Setters

- Start with `set`
- Provide write access to fields

#### Benefits

1. Control field access (read-only/write-only)
2. Validate values
3. Encapsulate implementation details

## Arrays and Strings

### Array Operations

- Length access:

  - Array length: `array.length`
  - String length: `string.length()`

- Array initialization methods:

  ```java
  int[] intArr = new int[] { 1, 2, 3, 4 };
  int[] intArr = new int[n];
  int intArr[] = new int[n];
  int[] intArr;
  ```

- Print array contents:
  - Use `Arrays.toString()`
  - Requires `import java.util.*`

### String Operations

> Note: Strings are immutable in Java

Common string methods:

- `isEmpty()` - Checks if string is empty
- `toUpperCase()` - Converts to uppercase
- `toLowerCase()` - Converts to lowercase
- `startsWith(prefix)` - Checks prefix
- `endsWith(suffix)` - Checks suffix
- `contains(...)` - Checks for substring
- `substring(beginIndex, endIndex)` - Extracts substring
- `replace(old, new)` - Replaces occurrences
- `trim()` - Removes leading/trailing whitespace
