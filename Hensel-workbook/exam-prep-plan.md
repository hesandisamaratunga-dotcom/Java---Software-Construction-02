# OOP in Java – Exam Prep Plan (trimmed)

Based on: mock exam (17.12.2025), Labs 1–3, lecture slides 1–10 (Prof. Antosch), Hensel workbook.
This version keeps **only the exercises that train what the labs and the exam ask for**. Everything else is cut.

The workbook chapters follow the lectures, but **from Chapter 5 on the numbers are shifted** (Chapter 5 is image processing, which isn't in the lectures):

| Topic | Lecture | Workbook chapter |
|---|---|---|
| Classes and objects | 3 | 3 |
| Strings, arrays, lists | 4 | 4 |
| Inheritance, polymorphism | 5 | **6** |
| Abstract classes, interfaces | 6 | **7** |

## What the exam tests (mock exam, 105 points)

| Part | Points | What it is |
|---|---|---|
| A: Explain 5 concepts with an example | 10 | encapsulation, polymorphism, constructor, interface, abstract class |
| B: Explain concepts | 15 | inheritance + `super`, overloading vs overriding, public/private/protected |
| C: True/False | 16 | rules like "a static method can access instance variables" |
| D: Fill in code | 12 | a `Circle` class: private field, constructor, getter, validating setter, `toString()` |
| E: Find bugs | 12 | missing `;`, `gpa = gpa`, static method using instance fields, missing `private` |
| F: Programming | 40 | `Contact` + `ContactBook` with an `ArrayList`: add/delete/search/display |

Almost everything is OOP (Chapters 3, 6, 7) plus one "entity class + manager class" program (Chapter 4).

## Where you are now

Chapter 2 is done. Chapter 3: Exercises 26, 27, 30 done; **next is 29**.

## This weekend: Lab 3 on Monday 14.12.

Lab 3 needs inheritance (Chapter 6) and abstract classes/interfaces (Chapter 7) **before** you finish Chapters 3 and 4.
So for now, jump ahead and come back to Chapter 4 after the lab.

| When | Do | Why |
|---|---|---|
| Sat | Ch. 3: **29**, **28 → 31 → 32**, **39** | finish the class basics: setters, overloaded constructors, `this(...)`, `static` counter |
| Sat | Ch. 3 questions 25–41 | short, and half of exam Part C |
| Sun | Ch. 6: **76 → 78 → 81 → 82 → 83** | `extends`, `super(...)`, overriding `toString()`, one list for all subclasses = Lab 3 Tasks 1 + 2 |
| Sun | Ch. 6 questions 44–56 | 48, 51, 53, 54 are almost exactly exam Part B |
| Sun | **Shapes** (below), Ch. 7 questions 57–67 | abstract class + interface = Lab 3 Task 3 |
| Sun evening | Read Lab 3 Tasks 1–3 in `SO2-Lab3/src/lab3/` and run them | check that you can explain every line |
| Mon morning | Skim Tasks 4–6 (partner's part), "Lab 3 checklist" below | every team member must explain all solutions |

### Lab 3 checklist: explain each in 1–2 sentences + point to the line in the code

- **Task 1:** `extends`, `super(...)` as first line, `protected`, `static` counter for the matriculation number, `final` constant `MAX_ANZAHL`
- **Task 2:** `abstract` class (no `new Vehicle()`), `abstract` method, `@Override`, `super.displayInfo()`, `Vehicle[]` with different subclasses = polymorphism / dynamic binding
- **Task 3:** `interface`, `implements Flyable, Swimmable` (many interfaces, one superclass), `default` method, `instanceof` + cast, interface as a type (`Flyable[]`)
- **Task 4:** `List` keeps order, `Set` blocks duplicates, `Map` finds by key; a `Comparator` lambda decides the sort order
- **Task 5:** Observer (registry informs listeners), Factory (creates objects by type name), Strategy (swap the grading rule at runtime), Singleton (one Logger)
- **Task 6:** own exception class `extends Exception`, `throw` / `throws` / `try-catch-finally`, try-with-resources closes the file

## Chapter 3: Classes and objects

**Exam:** Parts D and E, the `Contact` class in F, "constructor" and "encapsulation" in A.

| Ex. | Why |
|---|---|
| ~~26 → 30 Person, 27 Book~~ | done |
| **29 Book** | getters and setters from a UML diagram |
| **28 → 31 → 32 Song** | object inside an object, two constructors (overloading), `this(...)` |
| **39 Member** | `static` counter (same idea as the matriculation number in Lab 3) |
| **Questions 25–41** | all: class vs object, default constructor, `this` vs `this()`, `static` |

Cut: 33, 34, 35, 36, 37, 38, 40.
**Always make attributes `private`**, even if the exercise doesn't say so. Public attributes lose points.

## Chapter 6: Inheritance

**Exam:** all of Part B, "polymorphism" in A, several True/False statements.
One project (media library) that grows step by step, so do it in order:

| Ex. | Why |
|---|---|
| **76** | `Audio`, `Video`, `MediaLib`: a manager class with lists |
| **78** | `Duration` class. Needed, because 81 uses it |
| **81** | move the common fields into a base class `Media`: `extends`, `super(...)` |
| **82** | override `toString()` and call `super.toString()` |
| **83** | one `ArrayList<Media>` for everything = polymorphism |
| **Questions 44–56** | all. 56 is `==` vs `equals()` |

Cut: 77 (ImageSize), 79, 80. In 83 compare with your output from 78 instead of 80.
Keep the `Media` / `Audio` / `Video` code: it's your ready-made example for `super`, overriding and polymorphism.

## Chapter 7: Abstract classes and interfaces

**Exam:** "interface" and "abstract class" in A, three of the eight True/False statements.

| Ex. | Why |
|---|---|
| **Shapes** (extra, below) | abstract class + interface in one small program |
| **86 Container** | implement an interface (`Comparable`) and sort a list |
| **88 + 89 News** | `static` ID counter + manager class with search by ID |
| **Questions 57–67** | all. Very close to the True/False statements |

Cut: 84, 85, 87, 90, 91.

**Shapes (not in the workbook):**
- abstract class `Shape`: `name`, constructor, `getName()`, abstract `calculateArea()`
- `Circle` and `Rectangle` extend `Shape`
- interface `Resizable` with `void resize(double factor)`, implemented by both
- `main`: an `ArrayList<Shape>`, print every area in one loop

## Chapter 4: Strings, arrays, lists (after the lab)

**Exam:** `toString()` in D, and the `ArrayList` in F (40 points). Do this right after Lab 3.

| Ex. | Why |
|---|---|
| **41 Person** | `toString()`, `String.format` |
| **64 BookStack, 65 PersonQueue** | **most important:** manager class with an `ArrayList` = shape of exam Part F |
| **Library** (extra, below) | search and delete by name, which F needs and the workbook doesn't train |
| **Questions 42–43** | references and arrays |

Cut: everything else in Chapter 4 (you practised arrays, search and sort in Labs 1 and 2).

**Library (not in the workbook):** a `Library` class with a private `ArrayList<Book>`:
- `addBook(...)`: reject `null` and empty values
- `searchBook(title)`: ignore upper/lower case, return the `Book` or `null`
- `deleteBook(title)`: return `true` or `false` (find first, then remove; don't remove inside a for-each loop)
- `displayAllBooks()`: also handle the empty library

## Skip completely

Chapter 5 (image processing) and all math/physics exercises. They aren't in the lectures, the labs or the mock exam.

## UML: what you need

Class diagrams only (labs: draw first, then code):
- box with name / attributes / methods; `-` private, `+` public, `#` protected
- `name: String`, `getName(): String`; static = underlined, abstract = *italic*
- inheritance = solid line + hollow triangle; interface = dashed line + hollow triangle; aggregation = hollow diamond

## How to practise

1. **Concept cards** for the Part A/B terms: definition + 3–5 lines of code each. The exam always wants an example.
2. **Master one pattern: entity class + manager class** (Contact/ContactBook, Book/Library): private fields, constructor, getters, `toString()`, `ArrayList` with add (validated), delete, case-insensitive search, display. Repeat from a blank file until it takes **40 minutes without help**.
3. **Write a class on paper** once a week (Part D has no autocomplete).
4. **Bug checklist** for Part E: missing `;`, `x = x` instead of `this.x = x`, `static` method using instance fields, fields not `private`, missing `return`.
5. **Last week:** the mock exam under time pressure, **then** the solution.
