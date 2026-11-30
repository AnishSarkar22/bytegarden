# Classes vs Objects

## Objects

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
   3. See [Object Identity](/oops/README.md#object-identity) for details

## Class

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

## Memory Areas

- The **class** information (structure and methods) is stored once, in the Method Area
- A reference variable like `t` is a local variable, so it lives in the method's stack frame
- The actual **object** is created on the heap by `new`
- Multiple objects can exist at the same time, and each object has its own copy of the properties (instance fields)

For details, see [Stack and Heap Memory](../../core-concepts/memory/README.md).
