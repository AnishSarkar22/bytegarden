# Scanner Class

## Overview

- Located in `java.util` package
- Introduced in Java version 5.0
- Functions as a logical "pipe" between input source and program

## Basic Usage

```java
import java.util.Scanner;
Scanner s = new Scanner(System.in);  // System.in represents keyboard input
```

## Scanner with Decimal Points

```java
Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
```
