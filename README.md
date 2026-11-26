# Java Coursework

Labs and exercises from my Java programming classes. Each folder has one program. Most of them were about practicing a specific idea, like loops, classes, or arrays.

| Folder | What it does |
|---|---|
| `task1exercise1` | My first Java exercise. Prints a smiley face made of text. |
| `exercise2lab1` | Converts gallons to liters. |
| `exercise3lab1` | Takes your weight on Earth and tells you what it would be on Mars. |
| `project1lab1` | Breaks a dollar amount into quarters, dimes, nickels and pennies. |
| `office` | Asks for your age and years of citizenship and tells you if you can run for the House, the Senate, or neither. |
| `rps` | Rock, paper, scissors against the computer. |
| `GuessingGame` | Guess a number from 1 to 100 with "too high" or "too low" hints. You get points for guessing in 5 tries or fewer. |
| `ContDemo`, `ContDemo2`, `ContDemo3`, `ContDemo4` | Four different ways to print the even numbers from 0 to 100 with `for` and `while` loops. |
| `Calc`, `Calculator01`, `Calculator1` | A calculator class with static methods for square, absolute value and square root. |
| `calculator`, `calcTest` | Ask for a number and run it through the calculator methods. |
| `Die`, `DieTester` | A six-sided die class and a tester that rolls two dice and adds them. |
| `Lamp`, `LampTester` | A lamp class that can be turned on and off, plus a tester that checks its state. |
| `Swapper`, `SwapperDemo` | A class that holds two numbers and swaps them. |
| `Rational`, `RationalTest` | A fraction class that can negate, invert, reduce, add, and convert to a decimal. |
| `USMoney`, `USMoneyDemo` | Stores dollars and cents, carries extra cents over into dollars, and adds two amounts together. |
| `filling`, `filling2`, `filling3`, `filling4` | Fill an array of 30 numbers with a pattern: alternating signs, repeating pairs, powers of 2, and the Fibonacci sequence. |

## Run a program

```bash
cd GuessingGame
javac GuessingGame.java
java GuessingGame
```

Programs that use another class (like `DieTester` or `calcTest`) need that class's file in the same folder when you compile.
