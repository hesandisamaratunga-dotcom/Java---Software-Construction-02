# Hensel Workbook – Theory Answers

## Chapter 1 – Introduction

### Question 1. “Java source code is compiled into files that can be executed on any standard system (e.g.,Windows, Linux).” True or false?
True.
The Java compiler (javac) turns your .java source file into a .class file containing bytecode, which is the same on every platform.
It runs on any system that has a JVM. (Java Virtual Machine)

### Question 2. What is the purpose of a compiler?
translates source code (.java) into bytecode (.class) and reports syntax errors.

### Question 3. What is the purpose of the JVM?
loads the bytecode and executes it on the specific platform by translating it into machine code.

### Question 4. Explain the differences between a source file and bytecode.
- Source file (.java): human-readable code you write. It can't be executed directly.
- Bytecode (.class): machine-readable output of the compiler. It's platform-independent and is executed by the JVM.

## chapter 2 - Data Types

### Question 5. List all primitive integer data types.
- byte   8 bits
- short 16 bits
- int   32 bits
- long  64 bits

### Question 6. In what format are characters (data type `char`) encoded? How many bytes of memory are required per character?
- Unicode  2bytes(16 bits)

### Question 7. Which data type would you use to store 1-byte values ranging from 0 to 255?
int or short

### Question 8. What is the result of the operation 7/2?
3
### What is the result of 7./2?
3.5
### Question 9. What is the data type of the result of dividing an int value by a double value?
double
### Question 10. What is the data type of the result of dividing a double value by an int value?
double
### Question 11. What is the value of the following expression? (int) 7.1 + 3.5
(int) 7.1 = 7 
7 +  3.5 = 10.5
### Question 12. What is the value of the following expression? (3 + 4)/ 2* 3
9
### Question 13. What is the value of the following expression? 3 * 3 + 4 / 2
11
### Question 14. Which logical values are represented by the following numbers? 0, 1, 2, 745, -1
none, they're only numbers.
### Question 16. You use German umlauts in comments. Which characters will appear to a friend in Australia when he imports your software project onto his PC?
it depends on the file encoding.

## Programmfluss

### Question 17. Is it possible to control a switch statement using a char value?
yes
### Is it possible to control it using a double value?
no. Double can be used with if/else instead. 

### Question 18. What does the break statement do within a switch statement?
it goes out of the switch 

### Question 19. What does the continue statement do within a switch statement?
skips the rest of this round and start the next round.

### Question 20. List all types of loops.
for loop
while loop
do while loop 

### Question 21. When is it best to use a `for` loop, and when a `while` loop?
for = number of occurences are known
while = number of occurences are unknown
(a certain condition is known/specified.)

### Question 22. Explain the key difference between a `while` loop and a `do/while` loop.
while checks the conditions and starts the loop.   (may not run at all)
Do while loop starts the loop and then check the conditions. (runs at least once)

### Question 23. What does the `break` statement do in loops? What does the `continue` statement do?
- break ends the whole loop immediately.
- continue skips the rest of the current round and starts the next one.

### Question 24. A `while` loop is programmed to terminate if an integer variable `k` exceeds the value 100. Will the loop ever terminate if the loop body contains a `continue` statement?
Correct, it depends on where the continue is.



## Chapter 3 - Classes and Objects

### Question 25. What is the difference between a class and an object?
- Class: the blueprint. It defines the attributes and methods.
- Object: one concrete instance of a class, created with new and holding its own values.

Example: Person is a class, and new Person("Marc", "Hensel") is an object.

### Question 26. What is the difference between an object and an instance?
There is no real difference: both words mean the same thing. "Instance" just stresses which class the object belongs to.
For example, Marc is an instance of the class Person.

### Question 27. What is the name of the mechanism that frees up memory allocated to objects?
Mechanism: the Garbage Collector. It runs automatically in the background, and the JVM decides when.

### What condition must be met for the memory to be freed?

Condition: no reference (variable) points to the object anymore, so the program can't reach it. 
That happens, for example, after person1 = null;, after the variable is given a different object, or when the method that created the variable ends.

## Constructors

### Question 28. What is a default constructor?
- It's the constructor without parameters that Java adds automatically if you don't write any constructor yourself.
- It sets no values of its own, so all fields keep their defaults (0, false, null).
- As soon as you write your own constructor, Java no longer adds it. If you still want new Book() to work, you have to write an empty constructor yourself.

### Question 29. When does a class have a default constructor?
- Only when you write no constructor at all. Then Java adds one automatically.
- As soon as you write your own constructor, the default one is gone.

### Question 30. How many constructors does a class have if no constructor is written in its source code?**

Exactly **one**: the default constructor, which Java adds automatically.

### Question 31. Can a class have no constructor?

**No.** Every class has at least one constructor. 
If you don't write one, Java adds the default constructor automatically.

### Question 32. How can a constructor call another constructor of the same class?
- With `this(...)`, passing values that match the other constructor's parameters.
- It must be the first line of the constructor.
- Example: Song constructor 2 calls constructor 1 with 
`this(title, new Person(firstName, lastName))`.
## Variables and Methods
### Question 33. What is the main difference between a reference variable and a variable of a primitive data type?
- Primitive variable (int, double, boolean, char ...): stores the value itself.
- Reference variable (String, Person, arrays ...): stores only a reference (the address) to an object.

### Question 34. Name any three reference data types included in the Java SDK.
- String, Scanner, ArrayList
- Also possible: Random, Integer, LocalDate

### Question 35. What condition must be met for a variable to be initialized automatically?
- It must be a field (instance or class variable), declared in the class, outside any method.
- It then gets a default value: 0, 0.0, false or null.
- Local variables (inside a method) are never initialized automatically.

### Question 36. Which keyword marks class variables?
- `static`

### Question 37. How do class variables differ from instance variables?
- Instance variable: every object has its own copy (e.g. each member's id).
- Class variable (`static`): exists once, shared by all objects (e.g. lastId).
- Access a class variable through the class name, e.g. `Member.lastId`.


### Question 38. Comment on this statement: "The toString() method of a class always prints the values of the instance variables to the console."
- False, for two reasons:
- toString() prints nothing. It only returns a String (println then prints it).
- It doesn't automatically show the field values. If you don't override it, you get the class name and a hash code (e.g. Person@1b6d3586).


### Question 39. Can the this reference be used in a static method?
- No. A static method belongs to the class, not to an object, so there is no "this" object.

### Question 40. What is the difference between this and this()?
- `this` = the current object, e.g. `this.title` for the field.
- `this()` = calls another constructor of the same class (must be the first line).

### Question 41. Given `int a = 15; int b = a;` — do the variables a and b reference the same object?
- No. int is a primitive type, so there is no object at all.
- b gets its own copy of the value 15. Changing b later doesn't change a.












