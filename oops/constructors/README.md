# Constructors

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
- For example, see [this code](CylinderTest.java)
