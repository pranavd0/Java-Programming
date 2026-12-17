# Java-Programming

## Project Overview
This repository contains a structured collection of Core Java, Object-Oriented Programming (OOP), Exception Handling, Multithreading, Java Collections Framework, JDBC, Swing/AWT GUI, and Socket Networking programs organized progressively by curriculum topic. Every source file is organized for clarity, hands-on reference, and practical comparison across Java language constructs and collection implementations.

## Features
- **Topic-wise Curriculum Structure**: Follows the standard `Java-Programming` module hierarchy (`01-Java-Fundamentals` through `14-JDBC`, including all 11 `12-Collections-Framework/` sub-modules) plus `15-GUI-Programming` and `16-Networking`.
- **PascalCase Naming Conventions**: Every source file and primary class uses descriptive PascalCase naming reflecting its exact behavior.
- **Standardized In-File Documentation**: Each `.java` file includes a header block documenting file name, description, author, inputs, expected outputs, algorithm, complexity, and dependencies/assumptions where applicable.
- **Multi-File Package Architecture**: Demonstrates custom package creation (`Marvellous` and `Marvellous.Infosystem`) and cross-package imports in `08-Packages/`.
- **Collections Framework Comparisons**: Includes side-by-side demonstrations comparing `ArrayList` vs `LinkedList` vs `Vector`, `HashSet` vs `TreeSet`, and `HashMap` vs `Hashtable` vs `TreeMap`.
- **Full-Cycle Java Examples**: Covers `java.lang.Object` contract methods (`clone`, `equals`, `finalize`, `getClass`, `hashCode`, `toString`), JDBC MySQL integration, AWT/Swing event handling, and TCP client-server socket communication.

## Technologies Used
- **Language**: Java (OpenJDK 27 / `javac 25.0.5` verified)
- **Standard Libraries**: `java.lang`, `java.util`, `java.io`, `java.net`, `java.sql`, `java.awt`, `javax.swing`
- **Database Driver (JDBC)**: MySQL Connector/J (`com.mysql.cj.jdbc.Driver`)
- **Version Control**: Git & GitHub

## System Architecture
The repository progresses from language fundamentals and OOP foundations to concurrency, collections, database connectivity, desktop GUI, and socket networking:

```mermaid
flowchart LR
    A["01-03: Fundamentals, Objects & Constructors"] --> B["04-07: Inheritance, Polymorphism, Interfaces & Abstract"]
    B --> C["08-10: Packages, Exceptions & Multithreading"]
    C --> D["11-14: File I/O, Collections, Generics & JDBC"]
    D --> E["15-16: GUI & TCP Networking"]
```

For multi-file custom package compilation (`08-Packages/`):

```mermaid
flowchart LR
    P1["PPA.java (package Marvellous)"] --> C["javac -d ."]
    P2["LB.java (package Marvellous)"] --> C
    P3["Python.java (package Marvellous.Infosystem)"] --> C
    C --> D["PackageImportDemo.java (imports Marvellous.*)"]
```

## Project Structure
```text
Java-Programming/
├── 01-Java-Fundamentals/
│   ├── AddTwoNumbersScanner.java
│   ├── AgeEligibilityIfElse.java
│   ├── AgeRestrictionIfElse.java
│   ├── EvenOddIfElse.java
│   ├── ForLoopFourTimes.java
│   ├── ForLoopTenTimes.java
│   ├── HelloWorld.java
│   ├── SequencePrintDemo.java
│   └── WhileLoopDemo.java
├── 02-Classes-and-Objects/
│   ├── DynamicArrayClassDemo.java
│   ├── DynamicArraySumAverage.java
│   ├── EncapsulationDemo.java
│   ├── ObjectCloneDemo.java
│   ├── ObjectEqualsNewInstances.java
│   ├── ObjectEqualsOverrideDemo.java
│   ├── ObjectEqualsSameReference.java
│   ├── ObjectFinalizeDemo.java
│   ├── ObjectGetClassDemo.java
│   ├── ObjectHashCodeDemo.java
│   ├── ObjectToStringDefault.java
│   ├── ObjectToStringFormatted.java
│   ├── ObjectToStringOverride.java
│   ├── StudentCustomToString.java
│   ├── StudentDefaultToString.java
│   ├── StudentFormattedToString.java
│   └── StudentObjectsDisplay.java
├── 03-Constructors/
│   ├── ArithmeticConstructorsDemo.java
│   └── DefaultAndParameterizedConstructor.java
├── 04-Inheritance/
│   └── SingleLevelInheritance.java
├── 05-Polymorphism/
│   └── RuntimePolymorphismDispatch.java
├── 06-Interfaces/
│   ├── InterfaceFinalFieldDemo.java
│   ├── InterfaceImplementationDemo.java
│   ├── InterfaceUnimplementedMethodError.java
│   ├── MultipleInterfaceDistinctMethods.java
│   ├── MultipleInterfaceOverloadedMethods.java
│   └── MultipleInterfaceSameMethod.java
├── 07-Abstract-Classes/
│   └── AbstractClassImplementation.java
├── 08-Packages/
│   ├── LB.java
│   ├── PPA.java
│   ├── PackageImportDemo.java
│   └── Python.java
├── 09-Exception-Handling/
│   ├── CustomAgeInvalidException.java
│   ├── MethodExceptionPropagation.java
│   ├── MultipleCatchBlocksDemo.java
│   ├── ThrowsKeywordPropagation.java
│   ├── TryCatchArrayIndexOutOfBounds.java
│   ├── TryCatchFinallyArithmetic.java
│   ├── UnhandledArithmeticException.java
│   └── UnhandledArrayIndexException.java
├── 10-Multithreading/
│   ├── ConcurrentLoopThreads.java
│   ├── MainThreadExitBeforeChild.java
│   ├── MainThreadProperties.java
│   ├── RunnableMissingStartError.java
│   ├── ThreadByExtendingThread.java
│   ├── ThreadByImplementingRunnable.java
│   ├── ThreadJoinSynchronization.java
│   ├── ThreadNamingDemo.java
│   └── ThreadSleepExecution.java
├── 11-File-Handling/
│   └── .gitkeep
├── 12-Collections-Framework/
│   ├── ArrayList/
│   │   ├── ArrayListBasicOperations.java
│   │   ├── ArrayListContainsSearch.java
│   │   ├── ArrayListForLoopTraversal.java
│   │   ├── ArrayListIteratorTraversal.java
│   │   ├── ArrayListOfFloats.java
│   │   ├── ArrayListOfStrings.java
│   │   ├── ArrayListOfStudentObjects.java
│   │   ├── ArrayListRemoveElement.java
│   │   ├── ArrayListSizeAndGet.java
│   │   └── ArrayListSumAndClear.java
│   ├── LinkedList/
│   │   ├── LinkedListIteratorTraversal.java
│   │   ├── LinkedListOfStudentObjects.java
│   │   └── LinkedListStudentIteratorClear.java
│   ├── Vector/
│   │   ├── VectorBasicOperations.java
│   │   ├── VectorCustomCapacity.java
│   │   ├── VectorDefaultCapacity.java
│   │   ├── VectorDynamicCapacityGrowth.java
│   │   ├── VectorInsertAndRemove.java
│   │   └── VectorSetAndContains.java
│   ├── Stack/
│   │   ├── StackEmptyAndSearch.java
│   │   ├── StackPopAndPeek.java
│   │   └── StackPushAndCapacity.java
│   ├── Queue/
│   │   └── QueueUsingLinkedList.java
│   ├── PriorityQueue/
│   │   └── .gitkeep
│   ├── HashSet/
│   │   ├── HashSetBasicOperations.java
│   │   ├── HashSetContainsAndRemove.java
│   │   ├── HashSetDuplicateRejection.java
│   │   ├── HashSetUnorderedIntegers.java
│   │   └── HashSetUnorderedStrings.java
│   ├── TreeSet/
│   │   ├── TreeSetSortedIntegers.java
│   │   └── TreeSetSortedStrings.java
│   ├── HashMap/
│   │   ├── HashMapBasicOperations.java
│   │   ├── HashMapContainsKeyValue.java
│   │   ├── HashMapDuplicateKeyHandling.java
│   │   ├── HashMapDuplicateValueAndOverwrite.java
│   │   ├── HashMapEntrySetIteration.java
│   │   ├── HashMapGetByKey.java
│   │   ├── HashMapKeySetPrint.java
│   │   └── HashMapKeySetReference.java
│   ├── Hashtable/
│   │   ├── HashtableBasicOperations.java
│   │   └── HashtableEntrySetIteration.java
│   └── TreeMap/
│       └── TreeMapSortedEntryIteration.java
├── 13-Generics/
│   └── .gitkeep
├── 14-JDBC/
│   ├── JdbcDriverInitializationQuery.java
│   └── JdbcStudentSelectQuery.java
├── 15-GUI-Programming/
│   ├── AwtBasicFrame.java
│   ├── SwingBasicJFrame.java
│   ├── SwingButtonConsoleEvent.java
│   ├── SwingButtonDialogEvent.java
│   ├── SwingButtonLayoutDemo.java
│   └── SwingFrameCloseOperation.java
├── 16-Networking/
│   ├── TcpChatClientBasic.java
│   ├── TcpChatClientWithCleanup.java
│   ├── TcpChatServerBasic.java
│   └── TcpChatServerWithCleanup.java
├── .gitignore
└── README.md
```

## Prerequisites
- **JDK** (Java Development Kit 17 or newer; verified with `javac 25.0.5` / OpenJDK `27.0.1.0.3`)
- **MySQL & MySQL Connector/J JAR** (only required at runtime for `14-JDBC/`, with database `PPA55` and table `Student`)
- **Desktop Display Server** (X11/Wayland, only required at runtime for `15-GUI-Programming/`)

## Installation
```bash
git clone https://github.com/pranavd0/Java-Programming.git
cd Java-Programming
```

## Execution

### Compiling and Running a Single-File Program
```bash
javac 01-Java-Fundamentals/HelloWorld.java
java -cp 01-Java-Fundamentals HelloWorld
```

### Compiling and Running Custom Packages (`08-Packages/`)
Compile package classes with `-d .` to generate the `Marvellous/` package hierarchy, then compile and run `PackageImportDemo`:
```bash
cd 08-Packages
javac -d . PPA.java LB.java Python.java
javac -cp . PackageImportDemo.java
java -cp . PackageImportDemo
```

### Running JDBC Programs (`14-JDBC/`)
```bash
javac 14-JDBC/JdbcStudentSelectQuery.java
java -cp "14-JDBC:/path/to/mysql-connector-j.jar" JdbcStudentSelectQuery
```

### Running TCP Chat Server and Client (`16-Networking/`)
Open two terminals:
```bash
# Terminal 1 (Start Server first)
javac 16-Networking/TcpChatServerWithCleanup.java
java -cp 16-Networking TcpChatServerWithCleanup

# Terminal 2 (Start Client)
javac 16-Networking/TcpChatClientWithCleanup.java
java -cp 16-Networking TcpChatClientWithCleanup
```

> **Note:** `06-Interfaces/InterfaceUnimplementedMethodError.java` and `10-Multithreading/RunnableMissingStartError.java` are intentional negative examples illustrating compile-time language rules (missing interface method override and calling `start()` directly on `Runnable`); they are expected to fail compilation.

## Sample Input and Output

**`01-Java-Fundamentals/HelloWorld.java`**
```text
Jay Ganesh...
```

**`05-Polymorphism/RuntimePolymorphismDispatch.java`**
```text
Derived fun
base gun
Derived sun
base run
```

**`06-Interfaces/InterfaceFinalFieldDemo.java`**
```text
11
```

**`06-Interfaces/MultipleInterfaceDistinctMethods.java`**
```text
Inside fun
Inside gun
```

**`07-Abstract-Classes/AbstractClassImplementation.java`**
```text
Addition is:21
subtraction is:1
Multiplication is:110
```

**`08-Packages/PackageImportDemo.java`**
```text
inside fun of PPA
inside fun of LB
inside fun of Python
```

**`12-Collections-Framework/Vector/VectorDynamicCapacityGrowth.java`**
```text
[11, 21, 51, 101, 11, 21, 51, 101, 11, 21, 51, 101]
12
20
```

**`12-Collections-Framework/TreeSet/TreeSetSortedStrings.java`**
```text
[Amit, Bhushan, Chetan, Dipak, Gaurav]
```

**`12-Collections-Framework/TreeMap/TreeMapSortedEntryIteration.java`**
```text
Key : 11 Value : Amit
Key : 12 Value : Sagar
Key : 13 Value : Rohit
Key : 14 Value : Pooja
```

## Technical Concepts Implemented
- **Fundamentals & Control Flow**: `Scanner` I/O, sequential execution, `if-else` branching, `for` and `while` loops.
- **OOP & `java.lang.Object` Contract**: Encapsulation, constructor overloading, `this`, single-level inheritance, runtime polymorphism (dynamic method dispatch), abstract classes, interfaces (including multiple interface inheritance and `public static final` constants), `clone()`, `equals()`, `finalize()`, `getClass()`, `hashCode()`, and `toString()`.
- **Packages & Exception Handling**: Multi-level packages (`Marvellous.Infosystem`), checked vs unchecked exceptions, `try-catch-finally`, ordered multiple catch blocks, `throws`, and custom `Exception` subclasses.
- **Multithreading**: `Thread.currentThread()`, extending `Thread`, implementing `Runnable`, thread scheduling vs `join()`, `setName()`, and `Thread.sleep()`.
- **Collections Framework Comparisons**:

| Collection | Ordering | Duplicates | Thread-Safe | Notes |
| :--- | :--- | :--- | :--- | :--- |
| `ArrayList` | Insertion order | Allowed | No | Fast index access (`get`), resizable array |
| `LinkedList` | Insertion order | Allowed | No | Doubly linked list, also implements `Queue` |
| `Vector` | Insertion order | Allowed | Yes | Legacy synchronized list; doubles capacity (10 → 20) |
| `Stack` | LIFO | Allowed | Yes | Extends `Vector` with `push`, `pop`, `peek`, `search` |
| `HashSet` | Unordered (hash) | Rejected | No | Hash-backed unique elements |
| `TreeSet` | Sorted ascending | Rejected | No | Red-black tree natural ordering |
| `HashMap` | Unordered (hash) | Unique keys | No | Key overwrite on duplicate put; duplicate values allowed |
| `Hashtable` | Unordered (hash) | Unique keys | Yes | Synchronized legacy dictionary |
| `TreeMap` | Sorted by key | Unique keys | No | Entries ordered ascending by key |

- **JDBC, GUI & Networking**: MySQL JDBC driver loading and `ResultSet` iteration, AWT `Frame` / Swing `JFrame` + `JButton` + `ActionListener` + `JOptionPane`, and TCP `ServerSocket` / `Socket` full-duplex console chat.

## Testing
- All 111 `.java` files across the repository were checked with `javac 25.0.5` (OpenJDK `27.0.1.0.3`):
  - **108 standalone `.java` files** compiled cleanly.
  - **1 multi-file package demo** (`08-Packages/PackageImportDemo.java` with `PPA.java`, `LB.java`, `Python.java`) compiled and executed cleanly.
  - **2 intentional negative examples** (`06-Interfaces/InterfaceUnimplementedMethodError.java` and `10-Multithreading/RunnableMissingStartError.java`) failed compilation as designed.
- Representative programs across Fundamentals, Polymorphism, Interfaces, Abstract Classes, Packages, and Collections were executed and verified against expected outputs.

## Challenges and Learnings
- Recovering broken interface inheritance definitions (`InterfaceDemoXXXX.java`, `InterfaceDemoXXXXX.java`) and interface constant finality behavior (`InterfaceDemoXX.java`) from reference sources while keeping intentional error demos distinct.
- Fixing mismatched class-to-filename declarations (`ObjectGetClassDemo.java`, `HashSetUnorderedStrings.java`, and public class renames) required by `javac`.
- Understanding `Vector` automatic capacity doubling (`10 → 20` on the 11th insertion), `TreeSet`/`TreeMap` automatic sorting vs `HashSet`/`HashMap`, and `join()` synchronization for deterministic thread completion.

## Limitations
- `11-File-Handling/`, `12-Collections-Framework/PriorityQueue/`, and `13-Generics/` currently contain `.gitkeep` placeholders awaiting dedicated programs.
- `ObjectFinalizeDemo.java` uses `Object.finalize()` and `MainThreadProperties.java` uses `Thread.getId()`, both of which emit deprecation warnings on modern JDKs.
- `14-JDBC/` programs require a running local MySQL instance (`localhost:3306/PPA55`) and Connector/J JAR on the classpath at runtime; `15-GUI-Programming/` requires a graphical display; `16-Networking/` requires server and client launched together.

## Future Enhancements
- Add file I/O stream and serialization programs (`11-File-Handling/`).
- Add `PriorityQueue` comparator and min/max-heap demos (`12-Collections-Framework/PriorityQueue/`).
- Add custom generic classes, generic methods, and bounded wildcard examples (`13-Generics/`).

## Author
- **Name**: Pranav Dhawale
- **GitHub**: [pranavd0](https://github.com/pranavd0)
- **Email**: pranavdhawale2609@gmail.com

## Acknowledgements
- Guidance and classroom foundation from **Marvellous Infosystems** (Piyush Khairnar).
