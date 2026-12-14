# Java Placement Programs Repository

This repository contains a collection of Java programs demonstrating various programming concepts, from basic control structures to more intermediate algorithms. Each program was created as part of learning and practicing Java programming skills.

## Program List

### Day 1 - Basic Control Structures

1. **Main.java** - Even/Odd checker using bitwise AND operation
2. **PlacementChecker.java** - Even/Odd checker with descriptive class name
3. **NestedIfDivision.java** - Nested if statement for division and quotient check
4. **IfElseLadder.java** - If-else ladder equivalent to switch statement

### Day 2 - Loop Constructs

5. **WhileLoopExample.java** - Basic while loop demonstration
6. **NestedLoopFix.java** - Nested while-do-while loop with break statement
7. **ContinueLoopExample.java** - While loop with continue statement
8. **LabeledBreakExample.java** - Labeled break statement for nested loops

### Day 3 - Advanced Patterns & Number Theory

9. **DiscountCalculator.java** - Tiered discount calculation based on purchase amount
10. **ShoppingFestivalDiscount.java** - Shopping festival discounts with slabs
11. **SwitchFallThrough.java** - Java switch statement fall-through demonstration
12. **NumberVerification.java** - Square digit sum verification program
13. **HappyNumber.java** - Happy number checker (Stable/Unstable determination)
14. **EndlessEnergyMachine.java** - Alternative happy number program
15. **PrisonCells.java** - Prisoner's escape challenge (perfect squares)
16. **MonthlySavingsChallenge.java** - Monthly savings with daily increment calculation
17. **SecretNumberAuction.java** - Charity auction ticket with highest digit total
18. **MysteriousExhibitionCounter.java** - Digit sum transformation until single digit
19. **LockerCombination.java** - Largest/smallest digit extraction and combination
20. **NumericalIdentityCard.java** - Digit total divisibility check (Accepted/Rejected)
21. **ReverseNumber.java** - Reverses an integer input by the user
22. **PrimeNumberOptimized.java** - Prime number check with divisor printing and O(sqrt(n)) time complexity

### Day 4 - Spiral Patterns & Matrix Operations

21. **SpiralPattern.java** - Spiral number pattern using min of distances from edges
22. **SpiralMatrix.java** - Spiral matrix number pattern with layer-based calculation
23. **RightTriangle.java** - Right-angled triangle pattern (solid, left-aligned)
24. **HollowTriangle.java** - Hollow right triangle pattern (borders only)
25. **SShapePattern.java** - Letter S pattern using nested loops and conditional logic

## Repository Overview

- **Total Programs**: 25 Java files
- **Difficulty Levels**: Easy to Intermediate
- **Concepts Covered**: 
  - Control structures (if-else, switch, loops)
  - Nested conditions
  - Switch fall-through behavior
  - Happy number detection
  - Digital root calculation
  - Digit extraction (modulo and division)
  - Pattern printing (including number patterns)
  - Divisibility checks
  - Combination calculations
  - Spiral matrix generation

## How to Run

Each Java program can be compiled and run using the Java Development Kit (JDK):

```bash
javac ProgramName.java
java ProgramName
```

Input is typically provided via standard input (console), and output is displayed in the console.

## Sample Outputs / Base Outputs

### Pattern Programs Sample Outputs:

**LeftTriangle.java** (n=5):
```
*
**
***
****
*****
```

**RightTriangle.java** (n=5):
```
    *
   **
  ***
 ****
*****
```

**HollowTriangle.java** (n=5):
```
*
**
* *
*  *
*****
```

**SShapePattern.java** (n=7):
The program prints an S-shaped pattern using nested loops and conditional logic. The S shape appears as a 7x7 grid with stars forming the borders of the letter S.

SShapePattern.java (n=7) output:
```
********************
*                   
*                   
*                   
*                   
*                   
*                   
*                   
*                   
********************
                   *
                   *
                   *
                   *
                   *
                   *
                   *
                   *
                   *
********************
```

The pattern consists of:
- A top solid bar (row 1)
- A bottom solid bar (row n)
- A middle solid bar (row `mid = (n+1)/2`)
- Left-side stars in upper section (rows 2 to mid-1)
- Right-side stars in lower section (rows mid+1 to n-1)

Each row has exactly `n + 2` columns of output characters including spacing, creating the visual S shape when viewed together.

**SpiralPattern.java** (row=6):
```
1 1 1 1 1 1
1 2 2 2 2 1
1 2 3 3 2 1
1 2 3 3 2 1
1 2 2 2 2 1
1 1 1 1 1 1
```

**SpiralMatrix.java** (user input):
The SpiralMatrix program generates a spiral matrix with user-specified dimensions. The user provides the row size (n), and the program creates an n×n matrix with numbers arranged in a spiral pattern starting from the outer layer inward, with consecutive numbers placed in a clockwise direction.

**How to run:**
Input a positive integer for the matrix size (e.g., `6` for a 6×6 matrix).

**SpiralMatrix.java sample output for input `6`:**
```
1  2  3  4  5  6 
20 21 22 23 24  7 
19 32 33 34 25  8 
18 31 36 35 26  9 
17 30 29 28 27 10 
16 15 14 13 12 11 
```
Numbers 1 through (n×n) are placed in a spiral pattern, starting from the top-left corner (1) and moving clockwise inward, with each "layer" of the spiral containing consecutive numbers. The program reads the matrix size from standard input.

### Algorithm Programs Sample Outputs:

**Main.java** (input 8): Even
**Main.java** (input 5): Odd

**NumberVerification.java** (input 18): Digit Total: 9, Accepted
**NumberVerification.java** (input 19): Digit Total: 10, Rejected

**HappyNumber.java** (input 19): Stable
**HappyNumber.java** (input 7): Stable
**HappyNumber.java** (input 2): Unstable

**MysteriousExhibitionCounter.java** (input 9875): Final Value: 2, Transformations: 3
**MysteriousExhibitionCounter.java** (input 999): Final Value: 9, Transformations: 2
**MysteriousExhibitionCounter.java** (input 7): Final Value: 7, Transformations: 0

**LockerCombination.java** (input 58392): Largest Digit: 9, Smallest Digit: 2, Combination: 7
**LockerCombination.java** (input 7777): Largest Digit: 7, Smallest Digit: 7, Combination: 0
**LockerCombination.java** (input 4058): Largest Digit: 8, Smallest Digit: 0, Combination: 8

**NumericalIdentityCard.java** (input 18): Digit Total: 9, Accepted
**NumericalIdentityCard.java** (input 1729): Digit Total: 19, Accepted
**NumericalIdentityCard.java** (input 19): Digit Total: 10, Rejected

**ReverseNumber.java** (user input): Reverses an integer provided by the user.

ReverseNumber.java sample output:
- Input: `12345` → Output: `Original: 12345, Reversed: 54321`
- Input: `123` → Output: `Original: 123, Reversed: 321`
- Input: `-123` → Output: `Original: -123, Reversed: -321` (note: this simple implementation may not handle negative numbers correctly in all cases)
- Input: `1200` → Output: `Original: 1200, Reversed: 21` (trailing zeros are dropped)

The program reads an integer from standard input, reverses its digits using a while loop with modulo and division operations, and prints both the original and reversed values.

**PrimeNumberOptimized.java** - Prime number check with divisor printing and O(sqrt(n)) time complexity.

PrimeNumberOptimized.java sample output:
- Input: `12` → Output: `Divisors: 1 12 2 3`, `Divisor count: 6`, `12 is a Non-Prime number`
- Input: `7` → Output: `Divisors: 1 7`, `Divisor count: 2`, `7 is a Prime number`
- Input: `29` → Output: `Divisors: 1 29`, `Divisor count: 2`, `29 is a Prime number`
- Input: `100` → Output: `Divisors: 1 100 2 50 4 25 10 10`, `Divisor count: 9`, `100 is a Non-Prime number`

**Time Complexity Improvement:**
- **Basic Approach** (checking divisors from 1 to num): O(n) time complexity - iterates through all numbers up to `num`
- **Optimized Approach** (checking divisors from 1 to √num): O(√n) time complexity - only iterates up to the square root of `num`

**How the Optimized Approach Works:**
- If `i` is a divisor of `num`, then `num/i` is also a divisor
- When `i = num/i` (perfect square), we count it only once
- This reduces the number of iterations from `num` to `√num`, which is a significant improvement for large numbers
- For example, for `num = 100`:
  - Basic: 100 iterations
  - Optimized: 10 iterations (√100 = 10)

The program prints divisor pairs as they are found, showing both the small divisor `i` and the corresponding large divisor `num/i`.

## Program Day Classification

### Day 1 - Basic Control Structures
- Focus on fundamental decision-making and comparison operations
- Programs: Main.java, PlacementChecker.java, NestedIfDivision.java, IfElseLadder.java

### Day 2 - Loop Constructs  
- Focus on different types of loops and loop control statements
- Programs: WhileLoopExample.java, NestedLoopFix.java, ContinueLoopExample.java, LabeledBreakExample.java

### Day 3 - Advanced Patterns & Algorithms
- Focus on pattern printing, number theory, and complex algorithms
- Programs: DiscountCalculator.java through NumericalIdentityCard.java

### Day 4 - Spiral Patterns & Matrix Operations
- Focus on spiral number patterns and matrix layer-based calculations
- Sub-topics: Geometric patterns, alphabetic patterns, number patterns
- Programs: SpiralPattern.java, SpiralMatrix.java

## Repository URL

All programs are available at:
`https://github.com/saktheeshkanagaraj149-cell/placement.git`

---

*Repository for learning and practicing Java programming concepts. Programs organized by day for easy learning and access.*