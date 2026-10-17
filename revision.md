# Java Interview Questions (1–100) — Library Management System

## Part 1: Java basics — Questions 1–10

### 1. What is Java?

**Answer:** Java is a high-level, class-based, object-oriented programming language. It is designed to be portable across platforms using the Java Virtual Machine (JVM).

**Project example:** We write the library application in Java, compile it, and run it on a computer with a compatible Java runtime.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Library!");
    }
}
```

> **Interview tip:** Java is not purely object-oriented because it also has primitive types such as `int`, `char`, and `boolean`.

---

### 2. Why is Java platform-independent?

**Answer:** Java source code is compiled into bytecode. A compatible JVM can execute that bytecode on different operating systems.

```text
Main.java (Java source code)
        ↓
Java compiler (javac)
        ↓
Main.class (Bytecode)
        ↓
┌──────────────┬─────────────┬─────────────┐
│ Windows JVM  │  Linux JVM  │  macOS JVM  │
└──────────────┴─────────────┴─────────────┘
```

**Project example:** You can compile your library project on Windows and run it on Linux if a compatible Java runtime is available.

**Important distinction:**

- **JDK:** Tools for developing Java applications, including the compiler.
- **JRE:** Traditionally refers to the runtime components needed to run Java applications.
- **JVM:** Executes Java bytecode.

Modern JDK distributions commonly package the runtime directly, so a separate JRE installation isn't always needed.

---

### 3. What is the difference between JDK, JRE, and JVM?

| Component | Purpose |
|-----------|---------|
| JDK | Develop, compile, and run Java applications |
| JRE | Runtime environment, in the traditional terminology |
| JVM | Executes Java bytecode |

**Example:** `javac` comes with the JDK, while the `java` command launches the JVM to run your compiled application.

---

### 4. What is the difference between compilation and execution?

**Answer:** Compilation translates Java source code into bytecode. Execution involves the JVM loading and running that bytecode, using interpretation and potentially Just-In-Time (JIT) compilation.

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out library.Main
```

The first command compiles your project; the second runs its `Main` class.

---

### 5. What is the `main()` method?

**Answer:** It is the conventional entry point the Java launcher uses to start a standard Java application.

```java
public static void main(String[] args) {
    System.out.println("Library started");
}
```

- `public`: Accessible to the launcher.
- `static`: Can be invoked without first creating a `Main` object.
- `void`: Returns no value.
- `String[] args`: Holds command-line arguments.

---

### 6. What are primitive and reference data types?

**Answer:** Primitive types represent values such as numbers and Boolean values. Reference variables refer to objects or arrays.

```java
int loanPeriod = 14;
boolean available = true;

Book book = new Book("B101", "Java Basics", "Ravi");
```

Here, `int` and `boolean` are primitive types, while `book` is a reference variable.

**Follow-up:** A reference variable does not contain the entire `Book` object itself; it refers to that object.

---

### 7. What is the difference between declaration, initialization, and assignment?

```java
int fine;       // Declaration
fine = 50;      // Assignment and initialization
fine = 100;     // Reassignment
```

- **Declaration:** Introduces a variable.
- **Initialization:** Gives it its initial value.
- **Assignment:** Stores a value in it.

**Project example:** `int fine = 50;` could represent a calculated fine, although the actual project calculates fines using a fine-calculator class.

---

### 8. What are local, instance, and static variables?

**Answer:**

- **Local variable:** Declared inside a method or block.
- **Instance variable:** Belongs to an individual object.
- **Static variable:** Belongs to the class rather than to each instance.

```java
class Book {
    private String title;               // Instance variable
    private static int totalBooks = 0;  // Static variable

    void display() {
        int count = 1;                  // Local variable
        System.out.println(title);
    }
}
```

> **Important:** Static state is shared at the class level. In a multithreaded application, shared mutable static state may require synchronization.

---

### 9. What are the default values of Java fields?

**Answer:** Fields receive default values if you do not explicitly initialize them. Local variables do not receive the same automatic initialization and must be definitely assigned before use.

| Field type | Default |
|------------|---------|
| `int` | `0` |
| `boolean` | `false` |
| `double` | `0.0` |
| Object reference | `null` |
| `char` | `'\u0000'` |

**Project example:** If a `Book` has a `boolean available` field and the constructor doesn't set it, it defaults to `false`. Your constructor should deliberately establish the correct initial state instead of relying on defaults.

---

### 10. What are Java operators and control-flow statements?

**Answer:** Operators perform operations on values; control-flow statements decide which code runs and how often.

```java
if (book.isAvailable()) {
    System.out.println("Book can be borrowed");
} else {
    System.out.println("Book is unavailable");
}
```

Know these categories:

- **Arithmetic:** `+`, `-`, `*`, `/`, `%`
- **Comparison:** `==`, `!=`, `<`, `>`
- **Logical:** `&&`, `||`, `!`
- **Control flow:** `if`, `else`, `switch`, `for`, `while`, `return`

In the library project, control flow enforces borrowing rules before a loan is created.

---

## Part 2: Classes, objects, and OOP — Questions 11–25

These are especially important because your project is designed to practise object-oriented programming.

### 11. What is a class?

**Answer:** A class is a blueprint that defines the state and behaviour of a type of object.

```java
class Book {
    private String title;

    public String getTitle() {
        return title;
    }
}
```

The class defines what a book object contains and what operations it supports.

---

### 12. What is an object?

**Answer:** An object is an instance of a class.

```java
Book book1 = new Book();
Book book2 = new Book();
```

`book1` and `book2` can refer to two separate `Book` objects.

**Project example:** Each book registered in the library is represented by an object with its own ID, title, author, and availability.

---

### 13. What is a constructor?

**Answer:** A constructor initializes a new object. It has the same name as its class and has no return type.

```java
class Book {
    private final String id;
    private final String title;

    public Book(String id, String title) {
        this.id = id;
        this.title = title;
    }
}
```

The constructor ensures that a book receives its initial data when created.

---

### 14. What is constructor overloading?

**Answer:** Constructor overloading means providing multiple constructors with different parameter lists.

```java
class Example {
    private String name;

    Example() {
        this("Unknown");
    }

    Example(String name) {
        this.name = name;
    }
}
```

**Project application:** You might offer a convenience constructor for a book with default values, but avoid allowing invalid books just to make object creation easier.

---

### 15. What is the `this` keyword?

**Answer:** `this` refers to the current object.

```java
public Book(String id) {
    this.id = id;
}
```

The field is `this.id`; the constructor parameter is `id`.

**Follow-up:** `this(...)` can call another constructor in the same class and must be the first constructor invocation statement in the applicable Java versions, including Java 17.

---

### 16. What is encapsulation?

**Answer:** Encapsulation means keeping an object's internal state protected and providing controlled ways to access or change it.

```java
class Book {
    private boolean available = true;

    public boolean isAvailable() {
        return available;
    }

    public void markBorrowed() {
        if (!available) {
            throw new IllegalStateException("Already borrowed");
        }
        available = false;
    }
}
```

**Why this matters:** If every class could directly modify `available`, a caller could accidentally mark an already borrowed book as borrowed again or return a book that was never borrowed.

Your project uses methods such as `markBorrowed()` and `markReturned()` to control valid state transitions.

---

### 17. Why should fields generally be private?

**Answer:** Private fields prevent unrelated classes from directly changing an object's internal state.

Instead of this:

```java
book.available = false;
```

you expose a meaningful operation:

```java
book.markBorrowed();
```

The second approach lets `Book` validate the operation before changing its state.

> **Interview tip:** Private fields are not an absolute rule for every field, but they are a strong default for maintaining object invariants.

---

### 18. What is abstraction?

**Answer:** Abstraction exposes essential behaviour while hiding implementation details.

For example, a caller can request a fine:

```java
double fine = fineCalculator.calculateFine(loan, returnDate);
```

The caller doesn't need to know how overdue days are calculated internally.

**Project connection:** `FineCalculator` provides an abstraction; `StandardFineCalculator` implements the calculation.

---

### 19. What is inheritance?

**Answer:** Inheritance lets one class extend another and reuse or specialize its accessible behaviour.

```java
abstract class Member {
    private final String id;

    protected Member(String id) {
        this.id = id;
    }

    public abstract int getBorrowingLimit();
}

class StudentMember extends Member {
    StudentMember(String id) {
        super(id);
    }

    @Override
    public int getBorrowingLimit() {
        return 3;
    }
}
```

`StudentMember` inherits from `Member` and defines the student's borrowing limit.

---

### 20. What is polymorphism?

**Answer:** Polymorphism allows code to use a common parent type or interface while different implementations provide different behaviour.

```java
Member member = new StudentMember("S101");
System.out.println(member.getBorrowingLimit()); // 3

member = new FacultyMember("F101");
System.out.println(member.getBorrowingLimit()); // 5
```

The same method call produces different results depending on the actual object.

**Project use:** `LibraryService` can work with `Member` rather than requiring separate borrowing code for students and faculty.

---

### 21. What is method overriding?

**Answer:** Overriding occurs when a subclass provides its own implementation of an inherited instance method.

```java
@Override
public int getBorrowingLimit() {
    return 3;
}
```

The `@Override` annotation helps the compiler detect mistakes, such as accidentally using the wrong method signature.

---

### 22. What is method overloading?

**Answer:** Overloading means using the same method name with different parameter lists.

```java
void searchBook(String title) { }

void searchBook(String title, String author) { }
```

The compiler selects the applicable overload based on the arguments.

**Difference:** Overloading is resolved at compile time. Overridden instance-method implementations are selected dynamically at runtime.

---

### 23. What is an abstract class?

**Answer:** An abstract class cannot be instantiated directly and can define shared state and behaviour for subclasses.

```java
abstract class Member {
    private final String name;

    protected Member(String name) {
        this.name = name;
    }

    public abstract int getBorrowingLimit();
}
```

**Why use it here?** Students and faculty share member information but have different borrowing limits.

---

### 24. What is an interface?

**Answer:** An interface defines a contract that implementing classes agree to fulfil.

```java
interface FineCalculator {
    double calculateFine(Loan loan, LocalDate returnDate);
}
```

A class can implement that contract:

```java
class StandardFineCalculator implements FineCalculator {
    @Override
    public double calculateFine(Loan loan, LocalDate returnDate) {
        // Calculation logic
        return 0;
    }
}
```

The example's `return 0` is only a placeholder; the real implementation calculates the fine according to the configured policy.

**Project use:** You can replace the standard fine policy without forcing the service to depend on one specific implementation.

---

### 25. What is the difference between an abstract class and an interface?

| Abstract class | Interface |
|----------------|-----------|
| Can hold instance state | Primarily defines a contract; can also have constants and methods with implementations |
| Can have constructors | Has no instance constructors |
| A class can extend only one class | A class can implement multiple interfaces |
| Useful for a shared base type | Useful for a capability or interchangeable implementation |

**Project examples:**

- `Member`: an abstract base class for students and faculty.
- `BookRepository`: an interface for book storage.
- `FineCalculator`: an interface for fine-calculation policies.

Use an abstract class when types share meaningful state or base behaviour. Use an interface when you want to define a contract that potentially unrelated classes can implement.

---

## Part 3: More OOP concepts and project design — Questions 26–35

### 26. What is composition in Java?

**Answer:** Composition means one object contains or uses references to other objects to perform its work. It models a *has-a* relationship.

```java
class Loan {
    private final Book book;
    private final Member member;

    public Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
    }
}
```

A loan refers to the book being borrowed and the member borrowing it.

**Interview follow-up:** Inheritance models an *is-a* relationship; composition models a *has-a* relationship. Prefer composition when an object needs another object's functionality without being a specialized version of that object.

---

### 27. What is the difference between association, aggregation, and composition?

**Answer:** All three describe relationships between objects.

- **Association:** Two objects are related, such as a member borrowing a book.
- **Aggregation:** A whole groups objects that can exist independently.
- **Composition:** A whole owns its parts more strongly, often controlling their lifecycle.

**Project example:** A `Loan` is associated with a `Book` and a `Member`. Whether that relationship qualifies as aggregation or composition depends on the intended lifecycle and ownership rules—not merely on the presence of a field.

---

### 28. What is the `super` keyword?

**Answer:** `super` refers to the superclass portion of an object. It can call a superclass constructor or access an inherited method or field where permitted.

```java
class StudentMember extends Member {
    StudentMember(String id, String name) {
        super(id, name);
    }
}
```

Here, `super(id, name)` invokes the `Member` constructor.

**Why use it?** The parent class initializes the state it owns, rather than requiring every subclass to duplicate that logic.

---

### 29. What are access modifiers in Java?

**Answer:** Access modifiers control where classes and members can be accessed.

| Modifier | Accessibility |
|----------|---------------|
| `public` | Accessible wherever the declaring type/member is accessible |
| `protected` | Same package, plus qualifying subclass access |
| Package-private | Same package |
| `private` | Within the declaring top-level class's body, including its nested members |

**Project example:** `Book` fields are private because other classes should not change them arbitrarily.

> **Interview trap:** `protected` does not simply mean "accessible to all subclasses everywhere"; cross-package subclass access has additional restrictions.

---

### 30. What does `static` mean?

**Answer:** A static member belongs to the class rather than to a particular instance.

```java
class LibraryConfig {
    static final int LOAN_PERIOD_DAYS = 14;
}
```

You can access this constant through the class:

```java
int loanPeriod = LibraryConfig.LOAN_PERIOD_DAYS;
```

**Project use:** A fixed loan-period constant can be static. Individual loan dates should remain associated with individual loan objects.

---

### 31. What does `final` mean in Java?

**Answer:** Its meaning depends on what it modifies.

- **final variable:** Can be assigned only once.
- **final method:** Cannot be overridden.
- **final class:** Cannot be subclassed.

```java
private final String id;
```

A book's ID should not be reassigned after construction.

> **Important:** A `final` reference to a mutable object does not make the object itself immutable.

```java
final List<Book> books = new ArrayList<>();
books.add(new Book("B1", "Java", "Ravi")); // Allowed
```

The reference cannot point to another list, but the list can still change.

---

### 32. What is an immutable object?

**Answer:** An immutable object cannot change its observable state after construction.

A common design uses private final fields, controlled construction, no mutating methods, and defensive copies for mutable inputs and outputs.

**Project example:** The book's ID, title, and author can be immutable, while its availability changes through controlled methods.

**Interview follow-up:** Immutability simplifies reasoning and can improve thread safety, but it does not automatically make every object reachable from that object immutable.

---

### 33. What is the difference between `==` and `equals()`?

**Answer:**

- For primitives, `==` compares values.
- For references, `==` compares object identity.
- `equals()` compares according to the class's equality implementation.

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

**Project example:** If two `Book` objects represent the same book ID, your project can implement `equals()` so they compare equal even if they are separate objects.

---

### 34. Why should `hashCode()` be overridden when `equals()` is overridden?

**Answer:** Java requires equal objects to have equal hash codes.

If two books compare equal based on ID but have different hash codes, collections such as `HashSet` and `HashMap` may behave incorrectly.

```java
@Override
public int hashCode() {
    return Objects.hash(id);
}
```

If equality is based on `id`, the hash code should use the same identity basis.

**Remember:** Equal objects must have equal hash codes. Unequal objects are allowed to share a hash code.

---

### 35. What are the SOLID principles?

**Answer:** SOLID is a set of five object-oriented design principles.

| Principle | Meaning | Library example |
|-----------|---------|-----------------|
| **S** — Single Responsibility | One main reason for a class to change | Fine calculation separated from borrowing coordination |
| **O** — Open/Closed | Open to extension, closed to unnecessary modification | Add another fine-calculation policy |
| **L** — Liskov Substitution | Subtypes should honour the promises of their base types | A faculty member must remain usable wherever a `Member` is expected |
| **I** — Interface Segregation | Prefer focused interfaces | A repository contract should contain relevant storage operations |
| **D** — Dependency Inversion | High-level logic depends on abstractions | `LibraryService` depends on `BookRepository`, not directly on a storage implementation |

> **Interview tip:** Don't just recite the principles. Explain the problem each one prevents.

---

## Part 4: Strings, arrays, and basic data handling — Questions 36–45

### 36. Why is `String` immutable in Java?

**Answer:** Once a `String` object is created, its contents cannot be changed. Operations that appear to modify a string produce another string.

```java
String title = "Java";
title = title + " Basics";
```

The second statement assigns a new string value to `title`; it doesn't mutate the original string.

**Project use:** Book titles and member names can be represented using `String`.

---

### 37. What is the String pool?

**Answer:** The String pool is a JVM-managed mechanism for reusing certain string instances, especially string literals.

```java
String a = "Java";
String b = "Java";

System.out.println(a == b); // Typically true for these literals
```

Don't rely on `==` for text comparison. Use `equals()`.

---

### 38. What is the difference between `String`, `StringBuilder`, and `StringBuffer`?

| Type | Key property |
|------|--------------|
| `String` | Immutable |
| `StringBuilder` | Mutable; generally preferred for single-threaded string construction |
| `StringBuffer` | Mutable with synchronized methods |

**Project example:** When generating a large loan-history report, `StringBuilder` can efficiently assemble the output.

```java
StringBuilder report = new StringBuilder();
report.append("Loan History\n");
report.append("Book: Java Basics\n");
```

For ordinary small concatenations, you usually don't need to optimize prematurely.

---

### 39. How do you compare strings without considering case?

**Answer:** Use `equalsIgnoreCase()` for simple case-insensitive equality.

```java
"Java".equalsIgnoreCase("JAVA"); // true
```

For searching book titles, consider trimming user input and deciding how to handle whitespace and Unicode. For language-sensitive comparison or sorting, use `Collator` where appropriate.

---

### 40. What is an array?

**Answer:** An array is a fixed-length structure that holds elements of one component type.

```java
String[] bookIds = {"B101", "B102", "B103"};

System.out.println(bookIds[0]); // B101
System.out.println(bookIds.length); // 3
```

Array indexing starts at zero.

**Project use:** Arrays are useful for fixed-size data, but a library whose number of books changes frequently is usually better served by a collection.

---

### 41. What is the difference between an array and an `ArrayList`?

| Array | ArrayList |
|-------|-----------|
| Fixed length after creation | Grows or shrinks dynamically |
| Uses `length` | Uses `size()` |
| Can store primitives directly | Stores objects; primitive values use wrapper types |
| Built-in language feature | Collection framework class |

```java
List<String> titles = new ArrayList<>();
titles.add("Java Basics");
titles.add("Clean Code");
```

**Project use:** A collection can hold a variable number of loans or books.

---

### 42. What is a wrapper class?

**Answer:** A wrapper class represents a primitive value as an object.

Examples include `Integer`, `Double`, `Boolean`, and `Character`.

```java
int limit = 3;
Integer boxedLimit = limit; // Autoboxing
int value = boxedLimit;     // Unboxing
```

**Why needed?** Generic collections work with reference types, so `List<Integer>` is valid, but `List<int>` is not.

---

### 43. What are autoboxing and unboxing?

**Answer:** Autoboxing converts a primitive to its wrapper object; unboxing extracts the primitive value.

```java
Integer count = 5; // Autoboxing
int total = count; // Unboxing
```

**Pitfall:**

```java
Integer count = null;
// int total = count; // Throws NullPointerException
```

A `null` wrapper cannot be unboxed.

---

### 44. What is an enum?

**Answer:** An enum represents a fixed set of named constants.

```java
enum LoanStatus {
    ACTIVE,
    RETURNED
}
```

Then:

```java
if (loan.getStatus() == LoanStatus.ACTIVE) {
    System.out.println("Loan is still active");
}
```

**Why use it?** It prevents arbitrary status strings such as `"active"`, `"Active"`, `"borrowed"` and `"return"` from becoming inconsistent throughout the code.

---

### 45. What is the difference between `null` and an empty collection?

**Answer:** `null` means there is no object reference; an empty collection is a valid collection containing zero elements.

```java
List<Book> books = new ArrayList<>();

System.out.println(books.isEmpty()); // true
```

Prefer returning an empty collection for "no results" when that fits the API contract. It reduces unnecessary null checks.

---

## Part 5: Collections and generics — Questions 46–60

These are especially useful for explaining how your project stores books, members, and loans.

### 46. What is the Java Collections Framework?

**Answer:** It provides interfaces and classes for storing and manipulating groups of objects.

Important interfaces include:

- `List`
- `Set`
- `Queue`
- `Map` — part of the collections framework, although it does not extend `Collection`.

**Project use:** A repository can use a map for finding books by ID and a list for maintaining loan history.

---

### 47. What is the difference between `List`, `Set`, and `Map`?

| Type | Main characteristic | Example |
|------|---------------------|---------|
| `List` | Ordered sequence; duplicates allowed | Loan history |
| `Set` | No duplicate elements according to its equality rules | Unique member IDs |
| `Map` | Key-value associations; keys are unique | Book ID → Book |

Choose a collection according to the operations your application needs.

---

### 48. What is the difference between `ArrayList` and `LinkedList`?

**Answer:** `ArrayList` uses a resizable array. `LinkedList` uses a linked structure.

- `ArrayList` offers fast indexed access and is a common default.
- `LinkedList` offers efficient insertion/removal at an already-known position in its links, but locating that position can be slow.
- Actual performance depends on the workload.

**Project recommendation:** `ArrayList` is a sensible default for a library's loan history unless measurements or requirements justify another structure.

---

### 49. What is a `HashMap`?

**Answer:** A `HashMap` stores key-value pairs and uses hashing to locate entries.

```java
Map<String, Book> books = new HashMap<>();
books.put("B101", book);

Book found = books.get("B101");
```

**Project use:** The book ID is a natural key.

Average lookup is generally `O(1)`, assuming good hash distribution; worst-case behaviour can be slower.

---

### 50. What is the difference between `HashMap` and `LinkedHashMap`?

**Answer:** Both store key-value pairs, but `LinkedHashMap` maintains a defined encounter order, normally insertion order unless configured otherwise.

**Project example:** `InMemoryBookRepository` uses `LinkedHashMap`, so listing books can preserve the order in which they were inserted.

Choose `HashMap` if ordering is unnecessary; choose `LinkedHashMap` when predictable iteration order is useful.

---

### 51. What is a `TreeMap`?

**Answer:** A `TreeMap` keeps its keys sorted according to their natural ordering or a supplied comparator.

```java
Map<String, Book> books = new TreeMap<>();
```

For string IDs, the keys are sorted lexicographically by default, not necessarily in the numerical order a person expects.

Typical lookup, insertion, and removal operations take `O(log n)`.

---

### 52. How does a `HashMap` work internally?

**Answer:** It uses a key's hash code to help select a bucket, then uses equality checks to identify the correct key within that bucket. Modern implementations may use tree structures for certain heavily populated buckets.

A simplified sequence is:

1. Calculate the hash.
2. Locate the bucket.
3. Compare candidate keys.
4. Retrieve or update the value.

**Project follow-up:** Why override `equals()` and `hashCode()` on `Book`? So a hash-based collection can apply the intended equality rules consistently.

---

### 53. What are generics?

**Answer:** Generics allow classes, interfaces, and methods to work with specified types while providing compile-time type safety.

```java
List<Book> books = new ArrayList<>();
books.add(book);

// books.add("Not a book"); // Compile-time error
```

Without generics, code may need unsafe casts and can fail at runtime.

---

### 54. What is the diamond operator (`<>`)?

**Answer:** It allows the compiler to infer generic type arguments from the surrounding context.

```java
List<Book> books = new ArrayList<>();
```

The compiler infers `Book` for the constructor's type parameter.

This reduces repetition without removing type safety.

---

### 55. What is the difference between `Comparable` and `Comparator`?

**Answer:**

- `Comparable` defines a type's natural ordering through `compareTo()`.
- `Comparator` defines an ordering strategy through `compare()`.

```java
books.sort(Comparator.comparing(Book::getTitle));
```

**Project example:** You could sort books by title, author, or ID without changing the meaning of book equality.

---

### 56. What is `Optional` in Java?

**Answer:** `Optional<T>` represents a value that may or may not be present. It makes absence explicit in an API.

```java
Optional<Book> result = bookRepository.findById("B101");

Book book = result.orElseThrow(
    () -> new IllegalArgumentException("Book not found")
);
```

**Project use:** A repository can return `Optional<Book>` instead of returning `null` when no book matches the ID.

> **Important:** `Optional` is not a universal replacement for `null`, and calling `get()` without checking presence defeats much of its benefit.

---

### 57. What is the difference between `Iterator` and an enhanced `for` loop?

**Answer:** Both allow iteration over elements. An `Iterator` also exposes operations such as `hasNext()` and, where supported, `remove()`.

```java
for (Book book : books) {
    System.out.println(book.getTitle());
}
```

Use an enhanced `for` loop for simple traversal. Use an iterator when its specific operations are needed.

---

### 58. What is `ConcurrentModificationException`?

**Answer:** It can occur when a collection detects certain structural modifications while it is being iterated, outside the iteration mechanism permitted by that collection.

For example, removing an element directly from an `ArrayList` during an enhanced `for` loop can cause the exception.

Use an iterator's `remove()` when appropriate, or use a suitable alternative such as `removeIf()`.

**Interview nuance:** Fail-fast behaviour is best-effort; it is not a thread-safety guarantee.

---

### 59. What is the difference between `Collection` and `Collections`?

**Answer:**

- `Collection` is an interface for groups of elements.
- `Collections` is a utility class with static methods for operating on collections.

```java
Collections.sort(titles);
Collections.reverse(titles);
```

The similarly named types have different purposes.

---

### 60. What are streams in Java?

**Answer:** The Stream API processes data through operations such as filtering, mapping, sorting, and reducing.

```java
long activeLoans = loans.stream()
    .filter(loan -> loan.getStatus() == LoanStatus.ACTIVE)
    .count();
```

This counts active loans.

Understand the pipeline:

- `stream()` creates the stream.
- `filter()` selects matching elements.
- `count()` is a terminal operation that triggers processing.

Streams do not generally modify the source collection unless your operations explicitly cause side effects.

---

## Part 6: Exception handling — Questions 61–70

Your library application needs to handle situations such as a missing book, a borrowing-limit violation, or an attempt to return a loan twice.

### 61. What is an exception?

**Answer:** An exception is an event represented by an object that disrupts the normal flow of execution.

```java
int result = 10 / 0; // ArithmeticException
```

In your project, attempting to borrow an unavailable book can produce a domain-specific exception.

---

### 62. What is the difference between checked and unchecked exceptions?

**Answer:**

- **Checked exceptions:** The compiler requires them to be caught or declared, subject to Java's exception rules.
- **Unchecked exceptions:** Subclasses of `RuntimeException`; the compiler does not require callers to catch or declare them.

Examples:

```java
// Checked
IOException

// Unchecked
NullPointerException
IllegalArgumentException
```

**Project design:** You can choose checked or unchecked custom exceptions depending on how callers should handle the failure. Your `LibraryException` hierarchy should have a deliberate superclass and consistent handling strategy.

---

### 63. What is the difference between `try`, `catch`, and `finally`?

**Answer:**

- `try`: Contains code that may fail.
- `catch`: Handles a matching exception.
- `finally`: Usually runs when control leaves the try/catch construct, whether normally or exceptionally.

```java
try {
    // Perform an operation
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
} finally {
    System.out.println("Operation finished");
}
```

> **Important:** `finally` is not guaranteed to run in every conceivable situation, such as abrupt JVM termination.

---

### 64. What is the difference between `throw` and `throws`?

**Answer:** `throw` actually throws an exception object; `throws` declares exceptions that a method may propagate.

```java
void borrowBook() throws IOException {
    throw new IOException("Storage operation failed");
}
```

The example is illustrative. You would declare `IOException` in a library method only if that method's contract genuinely allows it to propagate.

---

### 65. What is a custom exception?

**Answer:** A custom exception represents a meaningful failure specific to your application.

```java
public class BookNotAvailableException
        extends RuntimeException {

    public BookNotAvailableException(String message) {
        super(message);
    }
}
```

**Project use:** It is clearer to report `BookNotAvailableException` than to use a generic exception for every business-rule violation.

---

### 66. Why should we not catch every exception and ignore it?

**Answer:** Swallowing exceptions hides failures and can leave the application in an inconsistent state.

**Bad practice:**

```java
try {
    libraryService.borrowBook(memberId, bookId);
} catch (Exception e) {
    // Ignore everything
}
```

Better practice is to catch exceptions at an appropriate boundary, report meaningful errors, and recover only when recovery is valid.

---

### 67. What is exception propagation?

**Answer:** Exception propagation occurs when a method does not handle an exception and it travels up the call stack to a caller.

**Project example:**

1. `Book.markBorrowed()` detects an invalid transition.
2. It throws an exception.
3. `LibraryService` may allow the exception to propagate.
4. `Main` or a user-interface layer catches it and displays a helpful message.

This separates business validation from presentation.

---

### 68. Can a `try` block have multiple `catch` blocks?

**Answer:** Yes. Different handlers can handle different exception types.

```java
try {
    libraryService.borrowBook(memberId, bookId);
} catch (BookNotAvailableException e) {
    System.out.println("That book is unavailable.");
} catch (BorrowingLimitExceededException e) {
    System.out.println("You have reached your limit.");
}
```

Catch more specific exception types before broader matching types.

---

### 69. What is try-with-resources?

**Answer:** It automatically closes resources that implement `AutoCloseable` when execution leaves the block.

```java
try (BufferedReader reader =
         Files.newBufferedReader(Path.of("books.txt"))) {
    System.out.println(reader.readLine());
}
```

**Project use:** This is helpful if you later load books from files. The reader is closed automatically, even if reading fails.

---

### 70. How should you handle a failed borrowing operation safely?

**Answer:** Validate the request before changing state, and ensure related changes remain consistent.

A safe conceptual sequence is:

1. Find the member.
2. Find the book.
3. Verify availability.
4. Verify the member's borrowing limit.
5. Create the loan.
6. Mark the book borrowed and record the loan safely.

**Important follow-up:** In a single-threaded, in-memory example, careful ordering may be sufficient for ordinary scenarios. In a concurrent or database-backed system, multiple updates may require synchronization or a transaction to avoid two users borrowing the same copy.

---

## Part 7: Methods, packages, and modern Java — Questions 71–80

### 71. What is a package in Java?

**Answer:** A package groups related classes and interfaces, helps organize code, and provides a namespace.

```java
package library.service;
```

**Project example:**

- `library.model`: Books, members, and loans.
- `library.repository`: Storage contracts and implementations.
- `library.service`: Business logic.

This organization helps prevent a single class from becoming responsible for everything.

---

### 72. What is an `import` statement?

**Answer:** An import statement lets source code refer to types using their simple names instead of their fully qualified names.

```java
import java.util.List;
import java.util.ArrayList;
```

Without imports, you could write `java.util.List<Book>` directly.

Imports do not copy a class into your project; they help the compiler resolve type names.

---

### 73. What is a Java access scope, and why does it matter?

**Answer:** Scope determines where a variable or name can be used. Access control determines which code can access a member.

```java
void calculateFine() {
    int overdueDays = 5;
    double fine = overdueDays * 10;
}
```

`overdueDays` and `fine` are local variables, so they cannot be referenced outside their scope.

> **Interview tip:** Don't confuse variable scope with access modifiers. They answer different questions.

---

### 74. Is Java pass-by-value or pass-by-reference?

**Answer:** Java is always pass-by-value. When an object reference is passed to a method, the value copied is the reference.

```java
void markUnavailable(Book book) {
    book.markBorrowed();
}
```

If the method receives a reference to a mutable book, it can mutate that book. But reassigning the parameter itself does not change the caller's reference.

```java
void replace(Book book) {
    book = new Book("B2", "New Book", "Ravi");
}
```

Calling `replace(existingBook)` does not make `existingBook` refer to the newly created object.

---

### 75. What is recursion?

**Answer:** Recursion occurs when a method calls itself, directly or indirectly.

```java
int factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * factorial(n - 1);
}
```

A recursive method needs a base case to stop the calls.

**Project relevance:** Recursion is not necessary for the main borrowing workflow, but it may be useful in tree traversal, hierarchical categories, or other algorithms.

---

### 76. What is a lambda expression?

**Answer:** A lambda is a concise way to provide an implementation for a functional interface.

```java
Comparator<Book> byTitle =
    (a, b) -> a.getTitle().compareTo(b.getTitle());
```

The lambda implements the comparator's comparison behaviour.

**Project use:** Lambdas are useful for sorting books, filtering active loans, and implementing small behaviours without creating separate classes.

---

### 77. What is a functional interface?

**Answer:** A functional interface has exactly one abstract method, making it suitable for lambda expressions and method references. It can still have default and static methods.

```java
@FunctionalInterface
interface FineRule {
    double calculate(int overdueDays);
}
```

Example:

```java
FineRule rule = days -> days * 10.0;
System.out.println(rule.calculate(5)); // 50.0
```

Your `FineCalculator` can also be designed as a functional interface if it has only one abstract method.

---

### 78. What is a method reference?

**Answer:** A method reference is a compact way to refer to an existing method when it matches the required functional-interface signature.

```java
books.forEach(System.out::println);
```

Here, `System.out::println` supplies the action for each element.

A method reference often replaces a lambda when the lambda simply calls an existing method.

---

### 79. What is the difference between `var` and explicit types?

**Answer:** Local-variable type inference lets Java infer a local variable's type from its initializer.

```java
var count = 10;       // int
var title = "Java";   // String
```

This does not make Java dynamically typed. The inferred type is still fixed at compile time.

**Restrictions:** `var` is for eligible local-variable declarations, not ordinary fields or method parameter declarations.

---

### 80. What are records in Java?

**Answer:** Records are concise classes intended primarily to model data carriers. They automatically provide component fields, accessors, and implementations of methods such as `equals()`, `hashCode()`, and `toString()`.

```java
public record BookSummary(String id, String title) {}
```

Usage:

```java
BookSummary summary =
    new BookSummary("B101", "Java Basics");

System.out.println(summary.title());
```

**Project use:** A record can represent a read-only summary returned to a user interface. Records are only shallowly immutable, so mutable components still need careful handling.

---

## Part 8: File handling, dates, and practical Java — Questions 81–87

### 81. How do you read a file in Java?

**Answer:** Modern Java provides file operations through `java.nio.file`, including `Path` and `Files`.

```java
Path path = Path.of("books.txt");

List<String> lines = Files.readAllLines(path);
```

This code can throw `IOException`, so the caller must handle or declare it.

**Project extension:** You could load sample books from a text file rather than hardcoding them in `Main`.

---

### 82. How do you write to a file?

**Answer:** Use `Files.writeString()` or related methods.

```java
Path path = Path.of("library-report.txt");

Files.writeString(path, "Library report");
```

This writes a simple report. By default, an existing file is replaced unless you specify different options.

> **Important:** Your current in-memory repository does not persist data. Saving a report is not the same as implementing durable database storage.

---

### 83. What is serialization?

**Answer:** Serialization converts an object's state into a form that can be stored or transmitted; deserialization reconstructs data from that representation.

Java supports object serialization, but native Java serialization has security and compatibility considerations. JSON is often a more practical format for application data exchange.

**Project extension:** You could store book records in JSON and load them when the application starts.

---

### 84. Why should you use `LocalDate` instead of storing dates as strings?

**Answer:** `LocalDate` represents a calendar date without a time or time zone. It supports date arithmetic and comparisons directly.

```java
LocalDate borrowDate = LocalDate.now();
LocalDate dueDate = borrowDate.plusDays(14);
```

A string such as `"17-10-2026"` requires parsing before safe date calculations and may be ambiguous.

**Project use:** Store the borrowing date and due date as `LocalDate`, then calculate overdue days from actual date values.

---

### 85. How do you calculate overdue days?

**Answer:** Use `ChronoUnit.DAYS.between()`.

```java
LocalDate dueDate = LocalDate.of(2026, 10, 1);
LocalDate returnDate = LocalDate.of(2026, 10, 6);

long overdueDays = Math.max(
    0,
    ChronoUnit.DAYS.between(dueDate, returnDate)
);
```

The overdue period here is five days.

**Interview follow-up:** Decide whether returning on the due date incurs a fine. With this calculation, it does not. The result also depends on the business's date and time-zone rules.

---

### 86. What is the difference between `LocalDate`, `LocalDateTime`, and `ZonedDateTime`?

**Answer:**

- `LocalDate`: Calendar date only.
- `LocalDateTime`: Date and time without a time zone.
- `ZonedDateTime`: Date and time with a time zone.

**Project use:** A simple library's due date may only need `LocalDate`. A system scheduling notifications across different countries may need time-zone-aware date-time types.

---

### 87. What is the difference between `double` and `BigDecimal` for money?

**Answer:** `double` uses binary floating-point representation, which cannot represent many decimal fractions exactly. `BigDecimal` supports decimal arithmetic with explicit precision and rounding rules.

```java
BigDecimal dailyFine = new BigDecimal("10.00");
BigDecimal totalFine = dailyFine.multiply(
    BigDecimal.valueOf(5)
);
```

The result is `50.00`.

**Project improvement:** For real financial calculations, use `BigDecimal` or an appropriate integer minor-unit representation. Also define currency, rounding rules, and whether fines can have fractions.

---

## Part 9: Multithreading and JVM internals — Questions 88–95

Even a small console application benefits from understanding these topics, especially if you later build a web service.

### 88. What is a thread?

**Answer:** A thread is an execution path within a process. A Java application can have multiple threads working concurrently.

```java
Thread thread = new Thread(
    () -> System.out.println("Background task")
);

thread.start();
```

`start()` schedules a new thread to execute the task. Calling `run()` directly would execute the method on the current thread instead.

---

### 89. What is the difference between concurrency and parallelism?

**Answer:**

- **Concurrency:** Multiple tasks make progress over overlapping periods.
- **Parallelism:** Multiple tasks execute at the same instant, typically on multiple processing cores.

A program can be concurrent without running tasks in parallel.

**Project example:** A future web-based library might handle requests from many users concurrently.

---

### 90. What is synchronization?

**Answer:** Synchronization coordinates access to shared mutable state to prevent certain race conditions and establishes memory-visibility guarantees.

```java
synchronized void increment() {
    count++;
}
```

**Project risk:** Two users might attempt to borrow the same book at nearly the same time. A check-then-update sequence without proper coordination can allow both operations to pass the availability check.

A synchronized method may help within one shared JVM object, but it does not coordinate multiple application instances or replace database transaction controls.

---

### 91. What is a race condition?

**Answer:** A race condition occurs when the outcome depends on the timing or interleaving of concurrent operations.

**Library scenario:**

1. Request A checks whether book `B101` is available.
2. Request B checks whether book `B101` is available.
3. Both see it as available.
4. Both attempt to create a loan.

The application needs an atomic operation or suitable concurrency control so that only one request succeeds.

---

### 92. What is the difference between `Runnable` and `Callable`?

**Answer:**

- `Runnable` represents a task that does not return a result through its method signature.
- `Callable<V>` represents a task that returns a result of type `V` and can throw checked exceptions.

```java
Callable<Integer> task = () -> 42;
```

A `Callable` can be submitted to an `ExecutorService`, which can return a `Future` representing its result.

---

### 93. What is the JVM memory model at a high level?

**Answer:** The JVM manages memory for objects, execution frames, and class-related information.

Key areas include:

- **Heap:** Typically where objects and arrays are allocated.
- **Java stacks:** Each thread has execution frames for method calls and local variables.
- **Metaspace:** Stores class metadata in typical HotSpot JVM implementations.
- **Program counter:** Tracks the current bytecode position for each thread.
- **Native method stacks:** Support native execution as required by the implementation.

**Project example:** `new Book(...)` creates an object, typically on the heap, and a local reference can point to it from a method's stack frame.

---

### 94. What is garbage collection?

**Answer:** Garbage collection reclaims memory occupied by objects that are no longer reachable according to the collector's reachability rules.

```java
Book book = new Book("B1", "Java", "Ravi");
book = null;
```

Setting `book` to `null` removes that reference, but it does not guarantee immediate collection. Another reachable reference may still point to the object.

> **Interview tip:** Java reduces manual memory-management work, but it does not eliminate memory leaks. Unintentionally retained objects can still consume memory.

---

### 95. What is the difference between stack and heap memory?

**Answer:** Conceptually, each thread has a stack for method frames, while the heap holds objects and arrays managed by the JVM.

```java
void addBook() {
    Book book = new Book("B1", "Java", "Ravi");
}
```

The local reference `book` belongs to the method's local execution state, while the `Book` object is typically allocated on the heap.

**Nuance:** The JVM can optimize allocations, so this is a useful conceptual model rather than a guarantee about every physical allocation.

---

## Part 10: Testing, clean code, and interview scenarios — Questions 96–100

These last five questions connect Java theory to the way you should build, test, and explain your project.

### 96. What is unit testing, and how would you test your Library Management System?

**Answer:** Unit testing verifies a small unit of code, usually a method or class, in isolation from unrelated dependencies.

For example, you could test whether a student has a borrowing limit of three books.

```java
@Test
void studentHasBorrowingLimitOfThree() {
    Member student = new StudentMember("S101", "Anu");

    assertEquals(3, student.getBorrowingLimit());
}
```

This is a JUnit 5-style example; the imports and test dependencies must be configured.

Other useful tests:

- A book starts in the expected availability state.
- Borrowing an unavailable book fails.
- A member cannot exceed the borrowing limit.
- Returning a loan calculates the correct fine.
- Returning the same loan twice fails.
- Looking up a missing book produces the expected error.

> **Interview tip:** Test both successful and unsuccessful scenarios. Business-rule failures are just as important as happy paths.

---

### 97. What is dependency injection?

**Answer:** Dependency injection means providing an object with the dependencies it needs instead of having it construct all of them internally.

```java
public class LibraryService {
    private final BookRepository bookRepository;
    private final FineCalculator fineCalculator;

    public LibraryService(
            BookRepository bookRepository,
            FineCalculator fineCalculator) {
        this.bookRepository = bookRepository;
        this.fineCalculator = fineCalculator;
    }
}
```

The application can create the service like this:

```java
LibraryService service = new LibraryService(
    new InMemoryBookRepository(),
    new StandardFineCalculator(10)
);
```

**Why is this useful?**

- The service can use different repository implementations.
- Tests can supply controlled test dependencies.
- The service does not need to know how those dependencies are constructed.

Constructor injection, as shown here, makes required dependencies explicit.

---

### 98. How would you replace the in-memory repository with a database?

**Answer:** Keep the repository interface and introduce another implementation that uses a database.

Conceptually:

```java
public interface BookRepository {
    void save(Book book);
    Optional<Book> findById(String id);
    List<Book> findAll();
}
```

Your existing implementation uses a `LinkedHashMap`. A database-backed implementation could use JDBC or an ORM such as JPA.

The service should continue depending on the interface:

```java
private final BookRepository bookRepository;
```

The database implementation would need to implement all required repository operations.

**Important practical details:**

- Configure the database connection.
- Map Java objects to database records.
- Handle SQL errors and transactions.
- Enforce unique book IDs.
- Prevent concurrent borrowing of the same physical copy.

This is the practical benefit of separating business logic from storage.

---

### 99. Suppose an interviewer asks you to explain your Library Management System. What would you say?

**Sample interview answer:**

> "I developed a console-based Library Management System in Java to practise object-oriented programming and layered application design.
>
> The model layer contains entities such as `Book`, `Member`, and `Loan`. I used inheritance to represent student and faculty members with different borrowing limits, and encapsulation to protect book state.
>
> The service layer coordinates operations such as borrowing and returning books, validating business rules before applying changes. I used a repository interface to separate storage from business logic, with an in-memory implementation backed by a `LinkedHashMap`. I also separated fine calculation behind an interface so the calculation policy can be replaced independently.
>
> The project uses collections, enums, custom exceptions, `Optional`, and Java's date API. Currently, it is a console application with in-memory storage, so data is not persisted between runs. My next improvement would be database persistence, automated tests, and stronger transaction handling."

**Why this answer works:** It explains the problem, architecture, Java concepts, design decisions, and limitations honestly.

---

### 100. If you had to add a new feature, how would you design it?

Imagine the interviewer asks:

> "Add a feature that allows members to reserve books that are currently unavailable. How would you implement it?"

**Answer:** I would first clarify the requirements and then design the feature in small, testable steps.

1. **Define the rules**
   - Can a member reserve a book they already borrowed?
   - Can they reserve the same book twice?
   - What happens when it becomes available?
2. **Add a reservation model**
   - Create a `Reservation` class with an ID, member, book, creation date, and reservation status.
3. **Separate responsibilities**
   - Introduce reservation-related service operations and a repository if reservation storage becomes necessary. Keep `Book` responsible for valid book-state transitions.
4. **Validate and test**
   - Test duplicate reservations, missing members, missing books, queue order, cancellation, and simultaneous requests.