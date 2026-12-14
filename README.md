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
22. **SpiralPattern.java** - Spiral number pattern using min of distances from edges
22. **SpiralMatrix.java** - Spiral matrix number pattern with layer-based calculation
23. **RightTriangle.java** - Right-angled triangle pattern (solid, left-aligned)
24. **HollowTriangle.java** - Hollow right triangle pattern (borders only)
25. **SShapePattern.java** - Letter S pattern using nested loops and conditional logic

### Day 4 - Spiral Patterns & Matrix Operations

- Focus on spiral number patterns and matrix layer-based calculations
- Sub-topics: Geometric patterns, alphabetic patterns, number patterns, prime number checking
- Programs: SpiralPattern.java, SpiralMatrix.java, RightTriangle.java, HollowTriangle.java, SShapePattern.java, PrimeNumberOptimized.java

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
  - Prime number checking with time complexity optimization
  - Geometric patterns (triangles)
  - Alphabetic patterns (S shape)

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

**SpiralPattern.java** (row=6):
```
1 1 1 1 1 1
1 2 2 2 2 1
1 2 3 3 2 1
1 2 3 3 2 1
1 2 2 2 2 1
1 1 1 1 1 1
```

**SpiralMatrix.java** (row=6):
```
1  2  3  4  5  6 
20 21 22 23 24  7 
19 32 33 34 25  8 
18 31 36 35 26  9 
17 30 29 28 27 10 
16 15 14 13 12 11 
```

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

**PrimeNumberOptimized.java** (input 12): Divisors: 1 12 2 3, Divisor count: 6, 12 is a Non-Prime number
**PrimeNumberOptimized.java** (input 7): Divisors: 1 7, Divisor count: 2, 7 is a Prime number
**PrimeNumberOptimized.java** (input 29): Divisors: 1 29, Divisor count: 2, 29 is a Prime number

**ReverseNumber.java** (input 12345): Original: 12345, Reversed: 54321

### Program Day Classification

#### Day 1 - Basic Control Structures
- Focus on fundamental decision-making and comparison operations
- Programs: Main.java, PlacementChecker.java, NestedIfDivision.java, IfElseLadder.java

#### Day 2 - Loop Constructs  
- Focus on different types of loops and loop control statements
- Programs: WhileLoopExample.java, NestedLoopFix.java, ContinueLoopExample.java, LabeledBreakExample.java

#### Day 3 - Advanced Patterns & Algorithms
- Focus on pattern printing, number theory, and complex algorithms
- Programs: DiscountCalculator.java through ReverseNumber.java

#### Day 4 - Spiral Patterns & Matrix Operations
- Focus on spiral number patterns and matrix layer-based calculations
- Sub-topics: Geometric patterns, alphabetic patterns, number patterns, prime number checking
- Programs: SpiralPattern.java, SpiralMatrix.java, RightTriangle.java, HollowTriangle.java, SShapePattern.java, PrimeNumberOptimized.java

## Repository URL

All programs are available at:
`https://github.com/saktheeshkanagaraj149-cell/placement.git`

---

*Repository for learning and practicing Java programming concepts. Programs organized by day for easy learning and access.*