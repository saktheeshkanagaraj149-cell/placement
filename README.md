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

### Day 4 - Spiral Patterns & Matrix Operations

21. **SpiralPattern.java** - Spiral number pattern using min of distances from edges
22. **SpiralMatrix.java** - Spiral matrix number pattern with layer-based calculation

## Repository Overview

- **Total Programs**: 22 Java files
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
The program prints an S-shaped pattern using nested loops and conditional logic. Due to monospace font rendering, the S shape appearance varies. The pattern features:
- Top and bottom horizontal bars (rows 1 and n)
- Middle horizontal bar (row `mid = (n+1)/2`)
- Upper section: a star (`*`) positioned on the left edge in rows above the middle
- Lower section: a star (`*`) positioned on the right edge in rows below the middle

Output for n=7 (7 characters per row):
```
*******   
*     
*     
*******
      *
      *
      *
```
Each row contains exactly 7 characters. The S-shape becomes recognizable when viewed in a monospace font, with the left-positioned stars in upper rows and right-positioned stars in lower rows forming the characteristic S curvature alongside the horizontal bars.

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
36 35 34 33 32 25
37 38 37 36 31 24
38 39 38 35 30 23
39 40 39 34 29 22
40 41 40 33 28 21
41 42 41 42 43 44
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
- Programs: SpiralPattern.java, SpiralMatrix.java

## Repository URL

All programs are available at:
`https://github.com/saktheeshkanagaraj149-cell/placement.git`

---

*Repository for learning and practicing Java programming concepts. Programs organized by day for easy learning and access.*