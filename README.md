# Notes

1. Primitive Data types cannot store null
2. Mostly reference data types are strings
3. To stop the outer loop using break statements (See NestedLoop.java)

4. byte: size 8 bits (1 byte), ranging from -128 to 127
5. short: size 16 bits (2 bytes), ranging from -32768 to 32767
6. char: size 16 bits (2 byte).
7. int: size 32 bits (4 bytes), ranging from -(2^31) to (2^31-1)
8. long: size 64 bits (8 bytes), ranging from -(2^63) to (2^63-1)
9. Use "array.length" to find length of an array
10. Use "string.length()" to find out length of a string.

11. When initializing a float variable, add letter "f" at last.
12. When initializing a long variable, add letter "L" at last.
13. The return type of a method that does not return a value: void.
14. The elements of a method are: Modifiers, list of parameters, method name, Return type or void, body of method.
15. A program cannot run without `main()` method (in java 7 or later)

16. Arrays can be initialized by using `int[] intArr = new int[] { 1, 2, 3, 4 };` or `int[] intArr = new int[n];` or `int intArr[] = new int[n];` or `int[] intArr;`.
17. Contents of array can be got by using "Arrays.toString()". Do not forget to import "import java.io.\*" and "import java.util.\*".
18. ****Varargs:**** Pass an arbitrary number of the same type of arguments to a method using a special syntax names varargs (variable-length arguments). **Can also pass an array as a varargs argument.** They are specified by 3 dots. For example:

                                public static void printNumberOfArguments(int... numbers) { 
                                            System.out.println(numbers.length);
                                }

    Now we can invoke the method by passing several integer numbers or an array of ints:

                                printNumberOfArguments(1);
                                printNumberOfArguments(1, 2);
                                printNumberOfArguments(1, 2, 3);
                                printNumberOfArguments(new int[] { }); // no arguments here
                                printNumberOfArguments(new int[] { 1, 2 });

19. To get first character in a string we can use "char inputChar = sc.next().charAt(0);". The charAt(0) value will give us the first character in a string.
20. ASCII Table: A to Z => 65 to 90, a to z => 97 to 122
21. Strings are immutable but we can create mutable strings using https://monica.im/share/chat?shareId=cVyysFuoSlOiQAEQ
22. The standard library of Java provides a lot of useful methods for processing strings:
    1. `isEmpty()` returns *true* if the string is empty, otherwise – *false*;
    2. `toUpperCase()` returns a new string in uppercase;
    3. `toLowerCase()` returns a new string in lowercase;
    4. `startsWith(prefix)` returns *true* if the string starts with the given string prefix, otherwise, *false*;
    5. `endsWith(suffix)` returns *true* if the string ends with the given string suffix, otherwise, *false*.
    6. `contains(...)` returns *true* if the string contains the given string or character;
    7. `substring(beginIndex, endIndex)` returns a substring of the string in the range: *beginIndex*, *endIndex - 1*.
    8. `replace(old, new)` returns a new string obtained by replacing all occurrences of old with new that can be chars or strings.
    9. `trim()` returns a copy of the string obtained by omitting the leading and trailing whitespace. Note that whitespace includes not only the space character, but mostly everything that looks empty: tab, carriage return, newline character, etc.
23. Final variables: Final keyword can be used to mark a variable as constant. Value of a final variable be assigned **exactly once** before using it. Eg- `final double PI = 3.1415;`.
24. If a final variable has not been assigned before using it, the compiler also will produce an error "variable might not have been initialized".

25. A field is a variable that stores data. It may have any type, including primitive types (int, float, boolean and so on) and classes **(even the same class)**. A class can have as many fields as you need.

                                class Patient {

                                    String name;
                                    int age;
                                    float height;
                                }

26. Create an instance of the class Patient using keyword new:
27. `java.lang` is a package that is automatically imported.
28. **Packages** group related classes. Usually, they are just folders in your source directory. purpose of distinguishing between classes with the same name.
29. Name of the file that is used to configure a module: *module-info.java*
30. Use for Java Modules:
    1. Private classes, methods, and fields to be truly private.
    2. Program to run even if the user doesn't have the JRE installed.
31. Using dot character without modifying local settings:

                                Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

32. **Method Overloading:** Multiple methods can have the same name with different parameters:

                                public static int abs(int a) { return (a < 0) ? -a : a; }
                                public static float abs(float a) { return (a <= 0.0F) ? 0.0F - a : a; }

    Impossible to declare more than one method with same signature. The below leads to compilation error `abs(int) is already defined`:

                                public static int abs(int a) { return (a < 0) ? -a : a; } // abs(int) is already defined
                                public static float abs(int a) { return (a < 0.0F) ? 0.0F - a : a; } // abs(int) is already defined

33. **Constructors:** Special methods that initialize a **new object** of the class. A constructor of a class is invoked when an instance is created using the keyword `new`. A constructor has:
                            1.  Has the same name as the class that contains it
                            2.  Has no return type (not even void)
34. Constructor overloading: same as method overloading.
35. To initialize the fields, the keyword `this` is used, which is a reference to the current object. Usually, the keyword `this` is used when an instance variable and a constructor or a method variable share the same name. `this` keyword helps to disambiguate these situations.
36. **getters:** Can read fields. getters start with `get`, followed by the variable name, with the first letter of the variable name capitalized. This convention applies to any type except boolean. A getter for a **boolean** field starts with `is`, followed by the variable name.
37. **setters:** Can write fields (modify). setters start with `set`, followed by the variable name, with the first letter of the variable name capitalized.
38. Advantages of using getters and setters:
                            1.  the fields of a class can be made read-only, write-only, or both
                            2.  a class can have total control over what values are stored in the fields
                            3.  users of a class don't know how the class stores its data and don't depend on the fields
39. 