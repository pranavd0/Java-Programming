# Java-Programming

## Overview
A topic-wise collection of **111 standalone Java programs** covering Core Java fundamentals, Object-Oriented Programming, `java.lang.Object` methods, exception handling, multithreading, the Java Collections Framework, JDBC, AWT/Swing GUI, and TCP socket networking. Each `.java` file is self-contained (with a multi-file custom package example in `08-Packages/`) and organized progressively for quick reference and practice.

## Repository Structure
```text
Java-Programming/
├── 01-Java-Fundamentals/
├── 02-Classes-and-Objects/
├── 03-Constructors/
├── 04-Inheritance/
├── 05-Polymorphism/
├── 06-Interfaces/
├── 07-Abstract-Classes/
├── 08-Packages/
├── 09-Exception-Handling/
├── 10-Multithreading/
├── 11-File-Handling/          (.gitkeep)
├── 12-Collections-Framework/
│   ├── ArrayList/
│   ├── LinkedList/
│   ├── Vector/
│   ├── Stack/
│   ├── Queue/
│   ├── PriorityQueue/         (.gitkeep)
│   ├── HashSet/
│   ├── TreeSet/
│   ├── HashMap/
│   ├── Hashtable/
│   └── TreeMap/
├── 13-Generics/               (.gitkeep)
├── 14-JDBC/
├── 15-GUI-Programming/
├── 16-Networking/
├── .gitignore
└── README.md
```

### Topics Covered
| Module | Programs | Focus Areas |
| :--- | :---: | :--- |
| `01-Java-Fundamentals/` | 9 | Output basics, `Scanner` arithmetic, sequential flow, `if-else`, `for` & `while` loops |
| `02-Classes-and-Objects/` | 17 | Encapsulation, dynamic array wrappers, `Object` methods (`clone`, `equals`, `finalize`, `getClass`, `hashCode`, `toString`) |
| `03-Constructors/` | 2 | Default & parameterized constructors, `this` reference |
| `04-Inheritance/` | 1 | Single-level inheritance and constructor chaining |
| `05-Polymorphism/` | 1 | Runtime polymorphism and dynamic method dispatch |
| `06-Interfaces/` | 6 | Interface contracts, `public static final` fields, multiple interface inheritance, intentional override error demo |
| `07-Abstract-Classes/` | 1 | Abstract vs concrete methods and subclass implementation |
| `08-Packages/` | 4 | Custom `Marvellous` and `Marvellous.Infosystem` packages with cross-package imports |
| `09-Exception-Handling/` | 8 | Unchecked exceptions, `try-catch-finally`, ordered catch blocks, `throws`, custom `Exception` subclass |
| `10-Multithreading/` | 9 | `Thread` subclassing, `Runnable`, `join()`, `setName()`, `sleep()`, intentional `Runnable.start()` error demo |
| `11-File-Handling/` | — | Placeholder (`.gitkeep`) |
| `12-Collections-Framework/` | 41 | `ArrayList` (10), `LinkedList` (3), `Vector` (6), `Stack` (3), `Queue` (1), `PriorityQueue` (`.gitkeep`), `HashSet` (5), `TreeSet` (2), `HashMap` (8), `Hashtable` (2), `TreeMap` (1) |
| `13-Generics/` | — | Placeholder (`.gitkeep`) |
| `14-JDBC/` | 2 | MySQL `Driver` loading (`Class.forName`) and `SELECT` query traversal via `ResultSet` |
| `15-GUI-Programming/` | 6 | AWT `Frame`, Swing `JFrame`, `JButton` layout, `ActionListener` events, `JOptionPane` dialogs |
| `16-Networking/` | 4 | TCP `ServerSocket` & `Socket` console chat with and without `try-catch` cleanup |

## Highlights
- **PascalCase Conventions**: Every source file and primary class uses descriptive PascalCase names (`camelCase` for methods/variables).
- **In-File Header Blocks**: Each `.java` file documents file name, description, author, inputs, expected output, algorithm, complexity, and dependencies/assumptions.
- **Side-by-Side Comparisons**: Contrasts `ArrayList` vs `LinkedList` vs `Vector`, `HashSet` vs `TreeSet`, and `HashMap` vs `Hashtable` vs `TreeMap`.
- **Intentional Compile-Time Error Examples**: Includes `06-Interfaces/InterfaceUnimplementedMethodError.java` and `10-Multithreading/RunnableMissingStartError.java` to demonstrate language constraints.

## Technologies & Prerequisites
- **JDK**: Java 17+ recommended (verified with `javac 25.0.5` / OpenJDK `27.0.1.0.3`)
- **MySQL + Connector/J JAR**: Required only at runtime for `14-JDBC/` (`localhost:3306/PPA55`, `Student` table)
- **Desktop Display**: Required at runtime for `15-GUI-Programming/`

## Usage

### Clone
```bash
git clone https://github.com/pranavd0/Java-Programming.git
cd Java-Programming
```

### Compile and Run Any Standalone Program
```bash
javac 01-Java-Fundamentals/HelloWorld.java
java -cp 01-Java-Fundamentals HelloWorld
```

### Compile and Run Custom Packages (`08-Packages/`)
```bash
cd 08-Packages
javac -d . PPA.java LB.java Python.java
javac -cp . PackageImportDemo.java
java -cp . PackageImportDemo
```

### Run JDBC Queries (`14-JDBC/`)
```bash
javac 14-JDBC/JdbcStudentSelectQuery.java
java -cp "14-JDBC:/path/to/mysql-connector-j.jar" JdbcStudentSelectQuery
```

### Run TCP Chat Server & Client (`16-Networking/`)
```bash
# Terminal 1
javac 16-Networking/TcpChatServerWithCleanup.java
java -cp 16-Networking TcpChatServerWithCleanup

# Terminal 2
javac 16-Networking/TcpChatClientWithCleanup.java
java -cp 16-Networking TcpChatClientWithCleanup
```

## Sample Outputs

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

**`12-Collections-Framework/TreeMap/TreeMapSortedEntryIteration.java`**
```text
Key : 11 Value : Amit
Key : 12 Value : Sagar
Key : 13 Value : Rohit
Key : 14 Value : Pooja
```

## Collections Framework Comparison
| Collection | Ordering | Duplicates | Thread-Safe | Notes |
| :--- | :--- | :--- | :--- | :--- |
| `ArrayList` | Insertion order | Allowed | No | Fast random access via `get()`, dynamic array |
| `LinkedList` | Insertion order | Allowed | No | Doubly linked list; also implements `Queue` |
| `Vector` | Insertion order | Allowed | Yes | Synchronized dynamic array (capacity doubles `10 → 20`) |
| `Stack` | LIFO | Allowed | Yes | Extends `Vector` with `push`, `pop`, `peek`, `search` |
| `HashSet` | Unordered (hash) | Rejected | No | Hash-backed unique elements |
| `TreeSet` | Sorted ascending | Rejected | No | Natural / lexicographical ordering |
| `HashMap` | Unordered (hash) | Unique keys | No | Overwrites value on duplicate key; allows duplicate values |
| `Hashtable` | Unordered (hash) | Unique keys | Yes | Synchronized legacy key-value map |
| `TreeMap` | Sorted by key | Unique keys | No | Entries ordered ascending by key |

## Verification & Notes
- **Compilation Check (`javac 25.0.5`)**: Out of 111 `.java` files, **108 standalone files** and the **`08-Packages/` multi-file build** compiled cleanly; the **2 intentional negative examples** (`InterfaceUnimplementedMethodError.java`, `RunnableMissingStartError.java`) failed compilation as designed.
- **Deprecation Notices**: `ObjectFinalizeDemo.java` (`finalize()`) and `MainThreadProperties.java` (`Thread.getId()`) emit deprecation warnings on newer JDKs while preserving standard curriculum syntax.
- **Placeholders**: `11-File-Handling/`, `12-Collections-Framework/PriorityQueue/`, and `13-Generics/` contain `.gitkeep` placeholders for future additions.

## Author
- **Name**: Pranav Dhawale
- **GitHub**: [pranavd0](https://github.com/pranavd0)
- **Email**: pranavdhawale2609@gmail.com

## Acknowledgements
- Guidance and classroom foundation from **Marvellous Infosystems** (Piyush Khairnar).
