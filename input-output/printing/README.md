# Printing

- Java provides a built-in class called `System`. `System` has a statc object called `Out`. `Out` is an object of `PrintStream` class.
- The `println()` method is overloaded to support different data types. (No separate methods for byte and short as they are treated as int)

## Printing Methods

1. `print()` - prints without a new line
2. `println()` - prints and moves cursor to next line
3. `printf()` - similar to C language's printf
   - Takes two main arguments: Format string; Variable arguments (varargs)
   - See [more info about printf()](https://www.w3schools.com/java/ref_output_printf.asp)
4. `format()` - for formatted output (similar to `printf()`)
   - Returns a Formatter or String
   - More flexibility for creating formatted strings
5. See [print examples](Print.java)
