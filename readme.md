# ☕ Java Programming — Learning Repository

![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Build](https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square&logo=apachemaven)
![Level](https://img.shields.io/badge/Level-Beginner%20to%20Intermediate-green?style=flat-square)
![IDE](https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=flat-square&logo=apache-netbeans-ide)
![License](https://img.shields.io/badge/License-MIT-lightgrey?style=flat-square)

> A well-structured Java learning repository built with Apache Maven and NetBeans IDE. Covers foundational Java programming topics — from basic I/O and data types to operators, control statements, and iterative practice exercises.

---

## 📁 Project Structure

```
Java/
│
├── BasicJava/                          # Hello World & output fundamentals
│   └── src/main/java/Basicjava/
│       ├── BioData.java                # First Java program — basic output
│       ├── BackslashN.java             # Newline escape sequence (\n)
│       ├── BackslashT.java             # Tab escape sequence (\t)
│       ├── DoubleQuote.java            # Escape characters in strings
│       └── CommentDemo.java            # Single-line & multi-line comments
│
├── BeginnerJava/                       # User input and Math library
│   └── src/main/java/com/mycompany/beginnerjava/
│       ├── InputDemo.java              # Scanner — reading int/String
│       ├── InputDemo2.java             # Multiple inputs from user
│       ├── InputDemo3.java             # Input with type conversion
│       └── Math__Class.java            # java.lang.Math methods
│
├── DataType/                           # Primitive data types & printf
│   └── src/main/java/com/mycompany/datatype/
│       ├── DataType.java               # byte, short, int, long, float, double, char, boolean
│       └── Printf.java                 # Formatted output with printf
│
├── Operator/                           # All Java operator categories
│   └── src/main/java/com/mycompany/operator/
│       ├── Arithmetic.java             # +, -, *, /, %
│       ├── Arithmetic2.java            # Mixed type arithmetic
│       ├── Assignment.java             # =, +=, -=, *=, /=, %=
│       ├── Unary.java                  # ++, --, unary +/-
│       ├── Unary2.java                 # Pre vs post increment
│       ├── Unary3.java                 # Unary in expressions
│       ├── Bitwise.java                # &, |, ^, ~, <<, >>
│       ├── Logical.java                # &&, ||, !
│       ├── Logical_2.java              # Compound logical expressions
│       ├── Conditional.java            # Ternary operator ?:
│       ├── Area.java                   # Area calculation (rectangle)
│       ├── Area2.java                  # Area calculation (circle)
│       └── Temperature.java            # °C to °F conversion
│
├── Control__Statement/                 # Decision & loop control flow
│   └── src/main/java/
│       ├── Selection/
│       │   ├── If.java                 # Simple if statement
│       │   ├── If__Else.java           # if-else (positive/negative check)
│       │   ├── Else_If_Ladder.java     # Else-if chain
│       │   ├── Even__Odd.java          # Even or Odd checker
│       │   ├── Vowel__Consonant.java   # Vowel or consonant (if-else)
│       │   ├── Switch__2.java          # Switch statement basics
│       │   ├── Switch__Digit_Spelling.java  # Switch: digit to word
│       │   ├── Switch__Vowel_Consonant.java # Switch: vowel/consonant
│       │   └── switch_day_enum.java    # Switch with enum (days of week)
│       │
│       ├── Iteration__Looping/
│       │   ├── For__1.java             # Basic for loop
│       │   ├── For__2.java             # For loop with conditions
│       │   ├── For__3.java             # Nested for loop
│       │   ├── For__4.java             # For loop — patterns
│       │   ├── While__1.java           # Basic while loop
│       │   ├── While__2.java           # While with user input
│       │   ├── While__3.java           # While — sum/accumulator
│       │   └── do_while__1.java        # Do-while loop
│       │
│       └── Jump/
│           ├── Break.java              # break statement in loops
│           └── Continue.java           # continue statement in loops
│
├── practice/                           # Mixed practice exercises
│   └── src/practice/
│       ├── Practice.java  – Practice16.java   # Progressive exercises 1–16
│       └── NewClass.java               # Additional scratch practice
│
└── Assignment/                         # Lab assignments (zipped)
    ├── Lab Problem 2.zip
    ├── Lab Problem 5.rar
    ├── Lab Problem 06.zip
    ├── Lab project 4.zip
    ├── LabProblem3.zip
    └── CCE -lab problem 2.zip
```

---

## 🧠 Topics Covered

| Module | Key Concepts |
|---|---|
| **BasicJava** | `System.out.println()`, escape sequences, comments |
| **BeginnerJava** | `Scanner`, user input, `Math` class methods |
| **DataType** | Primitives (`int`, `double`, `char`, `boolean`), `printf` formatting |
| **Operator** | Arithmetic, assignment, unary, bitwise, logical, ternary |
| **Control — Selection** | `if`, `if-else`, `else-if`, `switch`, `enum` |
| **Control — Looping** | `for`, `while`, `do-while`, nested loops |
| **Control — Jump** | `break`, `continue` |
| **Practice** | Mixed problem solving — real-world mini programs |
| **Assignment** | Academic lab problems submitted as archives |

---

## ⚙️ Prerequisites

| Tool | Version |
|---|---|
| Java JDK | 11 or higher |
| Apache Maven | 3.6+ |
| IDE | NetBeans 12+ (recommended) or IntelliJ IDEA / VS Code |

---

## 🚀 Getting Started

### Option A — Open with NetBeans

1. Launch **Apache NetBeans**
2. Go to **File → Open Project**
3. Navigate to any module folder (e.g., `BasicJava`, `Operator`)
4. NetBeans auto-detects the Maven `pom.xml` — click **Open Project**
5. Right-click the class file → **Run File**

### Option B — Build & Run with Maven

```bash
cd BasicJava
mvn compile
mvn exec:java -Dexec.mainClass="Basicjava.BioData"
```

### Option C — Compile manually with javac

```bash
cd BasicJava/src/main/java
javac Basicjava/BioData.java
java Basicjava.BioData
```

---

## 💡 Example — If-Else (Positive/Negative Check)

```java
package Selection;
import java.util.Scanner;

public class If__Else {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        if (num > 0) {
            System.out.println("Positive");
        } else {
            System.out.println("Negative");
        }
    }
}
```

---

## 💡 Example — Arithmetic Operators

```java
package com.mycompany.operator;

public class Arithmetic {
    public static void main(String[] args) {
        int num1 = 20, num2 = 10;
        
        System.out.println("Sum: "      + (num1 + num2));
        System.out.println("Sub: "      + (num1 - num2));
        System.out.println("Multiply: " + (num1 * num2));
        System.out.println("Divide: "   + (num1 / num2));
        System.out.println("Remainder: "+ (num1 % num2));
    }
}
```

---

## 📌 Notes

- Each module is an independent Maven project with its own `pom.xml` — they can be compiled and run separately.
- The `practice/` module uses a simpler project structure without Maven packaging.
- Lab assignments in the `Assignment/` folder are stored as `.zip` and `.rar` archives representing submitted academic work.
- `target/` folders contain compiled `.class` files and JAR artifacts generated by Maven — these do not need to be committed to version control.

---

## 🗂️ Recommended Learning Order

```
BasicJava → BeginnerJava → DataType → Operator → Control__Statement → practice
```

---

## 👨‍💻 Author

**Ashik** — BSc in Computer Science & Engineering  
*Writing Java programs from Hello World to beyond.*

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

