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