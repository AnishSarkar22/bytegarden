# Java Virtual Machine (JVM)

- A virtual machine within your computer
- Responsible for executing Java bytecode
- Acts as an intermediary between bytecode and the hardware

## Key Features of JVM

- **Platform Independence**: JVM allows Java programs to be executed on any device or operating system (**WORA** - Write Once, Run Anywhere)
- **Memory Management**: JVM manages memory through a process called garbage collection, which automatically deletes unused objects
- **Security**: JVM provides a secure execution environment by verifying bytecode before execution

## JVM Architecture

- **Class Loader**: Loads **_class_** files into memory. Object of that class also loaded in heap area. Supports Reflection API ![class loader image](/images/class-loader.png)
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
  ![JVM Architecture](/images/jvm.png)

## Memory Structure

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
