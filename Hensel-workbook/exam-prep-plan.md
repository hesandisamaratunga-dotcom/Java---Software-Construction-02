# OOP in Java – Exam Prep Plan

Based on: mock exam (17.12.2025), Lab 1, Lab 2, lecture slides 1–10 (Prof. Antosch), Hensel workbook.
The Hensel workbook is extra practice material. Its topics come in the same order as the lectures, but
**from Chapter 5 on the numbers don't match**, because the workbook adds an image processing chapter:

| Topic | Lecture | Workbook chapter |
|---|---|---|
| Imperative concepts | 2 | 2 |
| Classes and objects | 3 | 3 |
| Strings, arrays, lists | 4 | 4 |
| *Image processing (not in the lectures)* | – | *5 → skip* |
| Inheritance, polymorphism | 5 | **6** |
| Abstract classes, interfaces | 6 | **7** |

## What the exam actually tests (mock exam, 105 points)

| Part | Points | What it is |
|---|---|---|
| A: Explain 5 concepts with an example | 10 | encapsulation, polymorphism, constructor, interface, abstract class |
| B: Explain concepts | 15 | inheritance + `super`, overloading vs overriding, public/private/protected |
| C: True/False | 16 | rules like "a static method can access instance variables" |
| D: Fill in code | 12 | write a `Circle` class: private field, constructor, getter, setter with validation, methods, `toString()` |
| E: Find bugs | 12 | missing `;`, `gpa = gpa`, a static method using instance fields, a missing `private` |
| F: Programming | 40 | a `Contact` + `ContactBook` app with an `ArrayList` and add/delete/search/display |

**Conclusion:** almost everything is OOP (lectures 3, 5, 6) plus one "entity class + manager class" program.
Chapter 2 topics like math formulas, π series and bisection never appear. Chapter 2 only matters as the
basic tools: `if`, loops, `/` and `%`, `printf`, casting.

(The mock exam header says 90 min but lists 60 + 60 min. Ask which is correct.)

## Chapter 2: what to do

**Do these.** They cover the basics the labs and exam need:

| Ex. | Why |
|---|---|
| 7 TeamPlayers | `/` vs `%`, used constantly |
| 9 PeriodSeconds | `%`, `printf("%02d")` |
| 11 ThrowDice | random numbers; Lab 1 uses `Random` |
| 12 + 13 LeapYear | `if`/`else`, then the same logic with `&&` and `\|\|` |
| 14 MathCircle | `final` and validation, the same idea as the setter in exam Task D |
| 15 LoopTypes | `for`, `while`, `do/while`: you need loops in every lab and in Task F |
| 16 PrintNumbers | loops + even/odd with `%` |
| 19 DiceDistribution | counting in a loop, a pattern used all over the labs |
| **Questions 5–24** | quick check of the basics (`7/2`, `(int) 7.1 + 3.5`, `switch`, `break`/`continue`). The mock exam's True/False part is only about OOP, so the questions from Chapters 3, 6 and 7 matter more |

- **Optional, if you have time:** 3, 17, 18, 20
- **Skip:** 4, 5, 6, 8, 10, 21, 22, 23, 24, 25 (physics and math formulas, not Java practice)

From Chapter 3 on, the workbook becomes much more useful: classes, getters/setters, constructors, `static`.
**Spend most of your time on Chapters 3, 4, 6 and 7.**

## Chapter 3: Classes and objects (pp. 18–25)

**Exam:** Tasks D and E, the `Contact` class in Task F, and "constructor" and "encapsulation" in Task A.

**Do these, in this order.** Several exercises extend an earlier class, so keep working on the same files:

| Ex. | Why |
|---|---|
| 26 → 30 Person | first own class, then constructor + getters + `getFullName()` |
| 27 → 29 Book | getters and setters, reading a UML class diagram |
| 28 → 31 → 32 Song | an object inside another object, two constructors (overloading), `this(...)` |
| 33 TimePeriod | your Ex. 9 logic turned into a class |
| 34 Dice | your Ex. 11 + 19 turned into a class; overloaded `getCount()` |
| 38 MathFunctions | a `static` method: call it without an object |
| 39 Member | a `static` counter, the same idea as the person count in Lab 2 Task 1 |
| **Questions 25–41** | **all of them.** Class vs object, default constructor, `this` vs `this()`, `static` |

- **Skip:** 35, 36, 37 (parabolas and zero crossings), 40 (music frequencies)
- **Always make the attributes `private`**, even where the exercise doesn't say so. Public attributes lose points in the exam.

**Ready for the next chapter when:** you can write a class with private fields, constructor, getters and a
validating setter **on paper in 10 minutes**.

## Chapter 4: Strings, arrays, lists (pp. 26–34)

**Exam:** `toString()` in Task D, and the `ArrayList` in Task F (40 points).

| Ex. | Why |
|---|---|
| 41 Person, 42 Song | `toString()`, `String.format` |
| 44 + 45 StringAnalysis | go through a String with `charAt`, the same as Lab 1 Task 6 |
| 48 InitArray | fill and print an array |
| 51 + 52 RandomArray | an array inside a class, search and sort, the same as Lab 2 Task 4 |
| 55 DiceDistribution | your Ex. 19 again, with one array instead of six variables |
| **64 BookStack, 65 PersonQueue** | **most important:** a manager class with an `ArrayList`, the same shape as Task F |
| **Questions 42–43** | references and arrays |

- **Optional, if you have time:** 43, 46, 47, 49, 50, 53, 56, 61, 66
- **Skip:** 54, 57–60, 62, 63, 67, 68 (lottery statistics, matrices, zero crossings)

**Extra exercise (not in the workbook): Library.** The workbook never asks you to search or delete by name, but Task F does.
Write a `Library` class with a private `ArrayList<Book>` and these methods:
- `addBook(...)`: reject `null` and empty values
- `searchBook(title)`: ignore upper/lower case, return the `Book` or `null`
- `deleteBook(title)`: return `true` or `false`
- `displayAllBooks()`: also handle the empty library

Don't remove from a list inside a for-each loop and then keep looping: that can throw a `ConcurrentModificationException`.
Find the book first, then remove it.

## Chapter 5: Image processing (pp. 35–43)

**Skip the whole chapter** (Ex. 69–75). It's an application example and isn't in the lectures, the labs so far or the mock exam.

## Chapter 6: Inheritance (pp. 44–47)

**Exam:** all of Task B (15 points), "polymorphism" in Task A, and several True/False statements.

This chapter is **one project** (a media library) that grows step by step, so do it in order:

| Ex. | Why |
|---|---|
| 76 | `Audio`, `Video` and `MediaLib`: another manager class with lists |
| 77, 78 | add the `ImageSize` and `Duration` classes (objects inside objects) |
| **81** | **move the common fields into a base class `Media`:** `extends`, `super(...)` |
| **82** | **override `toString()`** and call `super.toString()` |
| **83** | **one `ArrayList<Media>` for everything = polymorphism** |
| **Questions 44–56** | **all of them.** 48, 51, 53 and 54 are almost exactly Task B; 56 is `==` vs `equals()` (Lab 2 Task 5) |

- **Optional:** 79, 80

Keep your `Media` / `Audio` / `Video` code. It's a ready-made example for `super`, overriding and polymorphism in Tasks A and B.

## Chapter 7: Abstract classes and interfaces (pp. 48–54)

**Exam:** "interface" and "abstract class" in Task A, and three of the eight True/False statements.

| Ex. | Why |
|---|---|
| 86 Container | implement an interface (`Comparable`) and sort a list |
| 88 + 89 News | `static` ID counter + manager class with `ArrayList` and search by ID |
| **Questions 57–67** | **all of them.** Very close to the True/False statements |

- **Optional:** 87 (write your own interface), 90, 91 (good, but harder)
- **Skip:** 84, 85 (math functions; they need the skipped Ex. 35–37)

**Extra exercise (not in the workbook): Shapes.** It replaces Ex. 84 without the math:
- an abstract class `Shape` with a `name`, a constructor, a normal method `getName()` and an abstract method `calculateArea()`
- `Circle` and `Rectangle` extend `Shape`
- an interface `Resizable` with `void resize(double factor)`, implemented by both
- in `main`: an `ArrayList<Shape>`, and print every area in one loop

This one program covers inheritance, overriding, polymorphism, abstract classes **and** interfaces.

## Why the prof wants UML

- **UML isn't in the mock exam.** It's a **design tool** for the labs: Lab 2 says to draw the diagram first and only code afterwards.
- **It trains what the exam awards points for:** which classes you need, which fields are `private` (−), which methods are `public` (+), their types and return types = "proper OOP design and encapsulation" in Task F.
- **Lab 2 Task 6 (Item + Inventory) has the same shape as exam Task F (Contact + ContactBook).** That UML is your plan for the exam program.
- **The workbook has UML too,** but only from Chapter 3 on (no classes in Chapter 2 yet).

**What you need to know about UML: class diagrams only.**
- A box with class name / attributes / methods
- `-` private, `+` public, `#` protected
- `name: String`, `getName(): String`, `setRadius(r: double): void`
- static = underlined, abstract = *italic*
- Arrows: inheritance (hollow triangle), interface (dashed + triangle), composition/aggregation (filled/hollow diamond)

In the exam, spend 3 minutes sketching the classes before coding Task F. It saves time.

## How to practise (beginner plan)

1. **After each lecture:** answer that chapter's workbook **questions** in `theory-answers.md` → material for Tasks B and C.
2. **Concept cards** for the Task A/B terms: definition + 3–5 line code example each. The exam always asks for an example.
3. **Workbook exercises:** Chapter 3 (Person, Book, Song, getters/setters, static), Chapter 4 (String, arrays, `ArrayList`), Chapter 6 (inheritance), Chapter 7 (abstract classes, interfaces). See the lists above.
4. **Master one pattern: entity class + manager class.** E.g. Contact/ContactBook, Item/Inventory, Book/Library, Student/Course:
   - private fields, constructor, getters, `toString()`
   - an `ArrayList` with add (with validation), delete, case-insensitive search returning an object or `null`, display (handle the empty case)
   - a `main` that tests everything

   Repeat it from a blank file until you can do it in **40 minutes without help**.
5. **Write code on paper** for Task D (no autocomplete). Write a class like `Circle` by hand once a week.
6. **Debugging checklist** for Task E: missing `;`, `x = x` instead of `this.x = x`, `static` method using instance fields, fields not `private`, missing getters, missing `return`, wrong types.
7. **Last week:** do the mock exam under exam time, **then** check the solution pages.
