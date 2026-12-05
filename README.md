# Java programming practice

Standalone beginner programs from the programming practice list.
Each solution is added with a separate commit and push.

## Run an exercise

Requires JDK 8 or newer.

```sh
mkdir -p build
javac -d build 01-basic-input-output/HelloWorld.java
java -cp build HelloWorld
```

Replace `HelloWorld` with the class name of the exercise you want to run.

## Exercises

| Program | Practice | Sample input |
| --- | --- | --- |
| [HelloWorld.java](01-basic-input-output/HelloWorld.java) | Print Hello World | `No input` |
| [PersonalDetails.java](01-basic-input-output/PersonalDetails.java) | Read name, age, and address | `Prabin Poudel / 20 / Kathmandu Nepal` |
| [DisplayTwoNumbers.java](01-basic-input-output/DisplayTwoNumbers.java) | Input and display two numbers | `12.5 -3` |
| [SimpleCalculator.java](01-basic-input-output/SimpleCalculator.java) | Calculate with +, -, *, /, and % | `8 + 2` |
| [SwapNumbers.java](01-basic-input-output/SwapNumbers.java) | Swap two numbers using a temporary variable | `2.5 -3.5` |
| [TemperatureConverter.java](01-basic-input-output/TemperatureConverter.java) | Convert Celsius and Fahrenheit in both directions | `C 0` |

## Basic mathematical programs

### Rectangle area and perimeter

[RectangleCalculator.java](02-basic-mathematical-programs/RectangleCalculator.java) accepts non-negative length and width, including zero, and prints results to two decimal places.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/RectangleCalculator.java
java -cp build RectangleCalculator
```

Sample input:

```text
5 3
```

Result (after the prompt):

```text
Area: 15.00
Perimeter: 16.00
```

### Circle area and circumference

[CircleCalculator.java](02-basic-mathematical-programs/CircleCalculator.java) accepts non-negative radius, including zero, and prints results to two decimal places.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/CircleCalculator.java
java -cp build CircleCalculator
```

Sample input:

```text
5
```

Result (after the prompt):

```text
Area: 78.54
Circumference: 31.42
```

### Simple interest

[SimpleInterest.java](02-basic-mathematical-programs/SimpleInterest.java) reads principal, annual percentage rate, and time in years (fractional years are allowed). Inputs must be finite and non-negative. Simple interest = principal × rate × years / 100; total amount = principal + interest. Results use two decimal places.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/SimpleInterest.java
java -cp build SimpleInterest
```

Sample input:

```text
1000 5 2
```

Result (after the prompt):

```text
Simple interest: 100.00
Total amount: 1100.00
```

### Compound interest

[CompoundInterest.java](02-basic-mathematical-programs/CompoundInterest.java) Reads principal, annual percentage rate, and time in years. Uses annual compounding: amount = principal × (1 + rate / 100)^years; interest = amount − principal. Fractional years use the same power formula. Inputs must be finite and non-negative; results use two decimal places.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/CompoundInterest.java
java -cp build CompoundInterest
```

Sample input:

```text
1000 5 2
```

Result (after the prompt):

```text
Compound interest: 102.50
Total amount: 1102.50
```

### Seconds to hours, minutes, and seconds

[SecondsConverter.java](02-basic-mathematical-programs/SecondsConverter.java) Reads one non-negative whole number on a line (up to 9223372036854775807). Uses division and remainder to split it into total hours, remaining minutes, and remaining seconds. Hours may exceed 23; minutes and seconds stay between 0 and 59.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/SecondsConverter.java
java -cp build SecondsConverter
```

Sample input:

```text
3661
```

Result (after the prompt):

```text
Hours: 1
Minutes: 1
Seconds: 1
```

### Average of numbers

[AverageOfNumbers.java](02-basic-mathematical-programs/AverageOfNumbers.java) reads a positive whole-number count on its own line, then that many finite numbers separated by whitespace. Negative values and decimals are allowed. It computes sum / count and displays the average to two decimal places. An overflowing running sum is reported instead of printing an invalid result.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/AverageOfNumbers.java
java -cp build AverageOfNumbers
```

Sample input:

```text
3
10 20 30
```

Result (after the prompts):

```text
Average: 20.00
```

### Percentage and grade

[PercentageAndGrade.java](02-basic-mathematical-programs/PercentageAndGrade.java) reads obtained marks and maximum marks, then calculates percentage = obtained / maximum × 100. Maximum marks must be positive; obtained marks must be between zero and maximum. Both values must be finite.

Example practice scale (not an institutional grading policy): A ≥ 90%, B ≥ 80%, C ≥ 70%, D ≥ 60%, E ≥ 50%, otherwise F. Grade comparisons use the unrounded percentage; the displayed percentage is rounded to two decimal places.

```sh
mkdir -p build
javac -d build 02-basic-mathematical-programs/PercentageAndGrade.java
java -cp build PercentageAndGrade
```

Sample input:

```text
425 500
```

Result (after the prompt):

```text
Percentage: 85.00%
Grade: B
```

## Decision-making

### Positive, negative, or zero

[NumberSign.java](03-decision-making/NumberSign.java) reads one finite floating-point number and uses `if/else` to classify it. Integers, decimals, and scientific notation are accepted. Both positive and negative zero are classified as zero. Values are interpreted using double-precision floating point.

```sh
mkdir -p build
javac -d build 03-decision-making/NumberSign.java
java -cp build NumberSign
```

Sample input:

```text
-12.5
```

Result (after the prompt):

```text
Negative
```

### Even or odd

[EvenOddChecker.java](03-decision-making/EvenOddChecker.java) reads one signed integer on a line and checks its remainder when divided by two. Zero and negative even numbers are even. Accepted range: −9223372036854775808 to 9223372036854775807. Decimals, extra tokens, and out-of-range inputs are rejected.

```sh
mkdir -p build
javac -d build 03-decision-making/EvenOddChecker.java
java -cp build EvenOddChecker
```

Sample input:

```text
-7
```

Result (after the prompt):

```text
Odd
```

### Largest of two numbers

[LargestOfTwo.java](03-decision-making/LargestOfTwo.java) reads two finite numbers and uses `if/else` to print the larger value. If they compare equal, it reports that both are equal. Integers, decimals, and scientific notation are accepted and interpreted using double-precision floating point; positive and negative zero compare equal.

```sh
mkdir -p build
javac -d build 03-decision-making/LargestOfTwo.java
java -cp build LargestOfTwo
```

Sample input:

```text
10 20
```

Result (after the prompt): `Largest: 20` (Java displays `20.0`).

### Largest of three numbers

[LargestOfThree.java](03-decision-making/LargestOfThree.java) reads three finite numbers and uses `if/else` comparisons to print the largest value. Tied maximum values are handled with `>=`. Integers, decimals, and scientific notation are accepted and interpreted using double-precision floating point; positive and negative zero compare equal.

```sh
mkdir -p build
javac -d build 03-decision-making/LargestOfThree.java
java -cp build LargestOfThree
```

Sample input:

```text
10 20 15
```

Result (after the prompt): `Largest: 20` (Java displays `20.0`).

### Leap year

[LeapYearChecker.java](03-decision-making/LeapYearChecker.java) reads one positive whole year and applies the Gregorian rule: divisible by 400, or divisible by 4 but not by 100. For example, 2000 is a leap year and 1900 is not. This exercise applies the rule to all accepted years, without modeling historical calendar changes. Accepted range: 1 to 9223372036854775807. Decimals and extra tokens are rejected.

```sh
mkdir -p build
javac -d build 03-decision-making/LeapYearChecker.java
java -cp build LeapYearChecker
```

Sample input:

```text
2024
```

Result (after the prompt):

```text
Leap year
```

### Voting eligibility (age-only practice)

[VotingEligibility.java](03-decision-making/VotingEligibility.java) reads one non-negative age in whole years and uses `if/else` with an example threshold of 18. This exercise checks only age, not citizenship, registration, or other voting requirements. The threshold is an exercise assumption rather than a complete eligibility determination. Accepted input range: 0 to 9223372036854775807; decimals and extra tokens are rejected.

```sh
mkdir -p build
javac -d build 03-decision-making/VotingEligibility.java
java -cp build VotingEligibility
```

Sample input:

```text
18
```

Result (after the prompt):

```text
Eligible by age.
```

### Grade calculation

[GradeCalculator.java](03-decision-making/GradeCalculator.java) reads one score out of 100, rather than calculating a percentage from marks. Uses the same example practice scale as PercentageAndGrade: A >= 90, B >= 80, C >= 70, D >= 60, E >= 50, otherwise F. The finite score must be in [0, 100]. Fractional scores use their unrounded value for comparison. This is an exercise scale, not an institutional grading policy.

```sh
mkdir -p build
javac -d build 03-decision-making/GradeCalculator.java
java -cp build GradeCalculator
```

Sample input:

```text
85
```

Result (after the prompt):

```text
Grade: B
```

### Divisible by 5 and 11

[DivisibleByFiveAndEleven.java](03-decision-making/DivisibleByFiveAndEleven.java) reads one signed 64-bit integer and uses remainder checks joined by && to test divisibility by both 5 and 11. Zero and negative multiples of 55 satisfy the condition. Accepted range: -9223372036854775808 to 9223372036854775807; decimals and extra tokens are rejected.

```sh
mkdir -p build
javac -d build 03-decision-making/DivisibleByFiveAndEleven.java
java -cp build DivisibleByFiveAndEleven
```

Sample input:

```text
55
```

Result (after the prompt):

```text
Divisible by both 5 and 11.
```

### Simple electricity bill

[ElectricityBillCalculator.java](03-decision-making/ElectricityBillCalculator.java) reads one finite, non-negative number of consumed units. Fractional units are allowed. Uses fictional progressive rates for practice: the first 100 units cost 1.50 each, the next 100 cost 2.50 each, and units above 200 cost 4.00 each. Each rate applies only to its slab. No fixed charge, tax, or surcharge is included; these are not utility tariffs. Output uses generic currency units and two decimal places.

```sh
mkdir -p build
javac -d build 03-decision-making/ElectricityBillCalculator.java
java -cp build ElectricityBillCalculator
```

Sample input:

```text
250
```

Result (after the prompt):

```text
Example bill: 600.00 currency units
```

## Switch programs

### Menu-driven calculator

[MenuCalculator.java](04-switch-programs/MenuCalculator.java) repeatedly displays a menu: 1 add, 2 subtract, 3 multiply, 4 divide, 5 remainder, 0 exit. Enter the choice and each operand on separate lines. Uses a switch for arithmetic and double-precision values; remainder uses Java `%` or C++ `std::fmod`. Invalid numeric choices, division/remainder by zero, and overflowing results return to the menu. Malformed or non-finite input ends the program with an error.

```sh
mkdir -p build
javac -d build 04-switch-programs/MenuCalculator.java
java -cp build MenuCalculator
```

Sample input (divide 9 by 2, then exit):

```text
4
9
2
0
```

Output includes `Result: 4.5` and `Goodbye.` along with the menus and prompts.

### Day number to day name

[DayName.java](04-switch-programs/DayName.java) reads one whole-number day and uses a switch to select its name. Mapping: 1 Monday, 2 Tuesday, 3 Wednesday, 4 Thursday, 5 Friday, 6 Saturday, 7 Sunday. Values outside 1-7 are rejected; malformed input, decimals, and extra tokens are rejected too.

```sh
mkdir -p build
javac -d build 04-switch-programs/DayName.java
java -cp build DayName
```

Sample input:

```text
3
```

Result (after the prompt):

```text
Wednesday
```

### Month number to month name

[MonthName.java](04-switch-programs/MonthName.java) reads one whole-number month and uses a switch to select its English Gregorian month name: 1 January through 12 December. Values outside 1-12, malformed input, decimals, and extra tokens are rejected.

```sh
mkdir -p build
javac -d build 04-switch-programs/MonthName.java
java -cp build MonthName
```

Sample input:

```text
10
```

Result (after the prompt):

```text
October
```

### Simple ATM menu

[SimpleATM.java](04-switch-programs/SimpleATM.java) simulates an account starting at 1000 whole currency units. Switch menu: 1 balance, 2 deposit, 3 withdraw, 0 exit. Enter every choice and amount on its own line. Amounts must be positive signed 64-bit integers; insufficient funds and balance overflow leave the balance unchanged. Invalid numeric choices and rejected transactions return to the menu; malformed input ends the program. Balance is kept only in memory and resets to 1000 on each launch. No banking connection or real transactions are involved.

```sh
mkdir -p build
javac -d build 04-switch-programs/SimpleATM.java
java -cp build SimpleATM
```

Sample input (deposit 250, withdraw 100, then exit):

```text
2
250
3
100
0
```

Output includes `Balance: 1250`, `Balance: 1150`, and `Goodbye.` along with the menus and prompts.

### Shape area calculator

[ShapeAreaCalculator.java](04-switch-programs/ShapeAreaCalculator.java) Offers rectangle (length × width), circle (π × radius²), and triangle (base × height ÷ 2). Select a shape, then enter its dimensions on separate lines. Dimensions must be finite and non-negative. Results are shown to two decimal places.

```sh
mkdir -p build
javac -d build 04-switch-programs/ShapeAreaCalculator.java
java -cp build ShapeAreaCalculator
```

Sample input: `2
5
`

### Print numbers 1 to 100

[PrintOneToHundred.java](05-basic-loops/PrintOneToHundred.java) Uses a for loop to print every integer from 1 through 100, one per line. No input is required.

```sh
mkdir -p build
javac -d build 05-basic-loops/PrintOneToHundred.java
java -cp build PrintOneToHundred
```

Sample input: `No input`

### Print even numbers from 1 to 100

[PrintEvenNumbers.java](05-basic-loops/PrintEvenNumbers.java) Uses a for loop that advances by two to print the even integers from 2 through 100, one per line. No input is required.

```sh
mkdir -p build
javac -d build 05-basic-loops/PrintEvenNumbers.java
java -cp build PrintEvenNumbers
```

Sample input: `No input`

### Print odd numbers from 1 to 100

[PrintOddNumbers.java](05-basic-loops/PrintOddNumbers.java) Uses a for loop that advances by two to print odd integers from 1 through 99, one per line. No input is required.

```sh
mkdir -p build
javac -d build 05-basic-loops/PrintOddNumbers.java
java -cp build PrintOddNumbers
```

Sample input: `No input`

### Sum from 1 to n

[SumOneToN.java](05-basic-loops/SumOneToN.java) Reads a whole number n from 0 through 4294967295 and calculates n × (n + 1) ÷ 2. It divides an even factor before multiplying, keeping the result within the signed 64-bit range. n = 0 gives a sum of zero.

```sh
mkdir -p build
javac -d build 05-basic-loops/SumOneToN.java
java -cp build SumOneToN
```

Sample input: `10`

### Multiplication table

[MultiplicationTable.java](05-basic-loops/MultiplicationTable.java) Reads a signed integer and prints its first ten multiples. The input is limited to ±922337203685477580 so every product fits in a signed 64-bit integer. Negative numbers and zero are supported.

```sh
mkdir -p build
javac -d build 05-basic-loops/MultiplicationTable.java
java -cp build MultiplicationTable
```

Sample input: `7`

### Power of a number

[PowerCalculator.java](05-basic-loops/PowerCalculator.java) Reads a finite floating-point base and an integer exponent from -1024 through 1024. A loop multiplies the base by itself; negative exponents return the reciprocal. The result is printed with up to 10 significant digits. Zero with a negative exponent, non-finite inputs, and overflow are reported.

```sh
mkdir -p build
javac -d build 05-basic-loops/PowerCalculator.java
java -cp build PowerCalculator
```

Sample input: `2 10`

### Count digits in a number

[CountDigits.java](05-basic-loops/CountDigits.java) Reads one signed 64-bit integer and counts its base-10 digits with a do/while loop. The minus sign is not counted; zero has one digit. Decimals, extra values, and integers outside the signed 64-bit range are rejected.

```sh
mkdir -p build
javac -d build 05-basic-loops/CountDigits.java
java -cp build CountDigits
```

Sample input: `-12345`

### Reverse a number

[ReverseNumber.java](06-number-based/ReverseNumber.java) Reads a signed 64-bit integer and reverses its decimal digits with a loop. Leading zeroes in the reversed result disappear; a minus sign stays at the front. If the reversed value cannot fit in a signed 64-bit integer, the program reports it.

```sh
mkdir -p build
javac -d build 06-number-based/ReverseNumber.java
java -cp build ReverseNumber
```

Sample input: `-120`

### Palindrome number

[PalindromeNumber.java](06-number-based/PalindromeNumber.java) Checks whether a non-negative signed 64-bit integer reads the same forward and backward. Uses a half-reversal loop to avoid overflowing while reversing large values. Negative numbers are not considered palindromes; zero is a palindrome.

```sh
mkdir -p build
javac -d build 06-number-based/PalindromeNumber.java
java -cp build PalindromeNumber
```

Sample input: `12321`

### Armstrong number

[ArmstrongNumber.java](06-number-based/ArmstrongNumber.java) For a non-negative signed 64-bit integer, counts its decimal digits and checks whether the sum of each digit raised to that count equals the original number. For example, 153 = 1³ + 5³ + 3³. Negative numbers are rejected; zero is an Armstrong number.

```sh
mkdir -p build
javac -d build 06-number-based/ArmstrongNumber.java
java -cp build ArmstrongNumber
```

Sample input: `153`

### Prime number

[PrimeNumber.java](06-number-based/PrimeNumber.java) reads one signed 32-bit whole number and checks whether it is prime by trying divisors up to its square root. Numbers below 2 are not prime. Decimals, extra tokens, and out-of-range values are rejected.

```sh
mkdir -p build
javac -d build 06-number-based/PrimeNumber.java
java -cp build PrimeNumber
```

Sample input: `29` (result: `Prime number`)

### Prime numbers in a range

[PrimeNumbersInRange.java](06-number-based/PrimeNumbersInRange.java) reads an inclusive start and end as signed 32-bit whole numbers, then prints every prime in that range. Ranges may include negative numbers; values below 2 are skipped. The start must not exceed the end, and extra or invalid input is rejected.

```sh
mkdir -p build
javac -d build 06-number-based/PrimeNumbersInRange.java
java -cp build PrimeNumbersInRange
```

Sample input: `10 30` (result: `11 13 17 19 23 29`)

### Fibonacci series

[FibonacciSeries.java](06-number-based/FibonacciSeries.java) reads a term count from 0 to 93 and prints that many Fibonacci numbers starting with 0, 1. The 93-term limit keeps every printed value within a signed 64-bit integer. Zero terms prints `No terms`; invalid counts and extra input are rejected.

```sh
mkdir -p build
javac -d build 06-number-based/FibonacciSeries.java
java -cp build FibonacciSeries
```

Sample input: `10` (result: `0 1 1 2 3 5 8 13 21 34`)

### Perfect number

[PerfectNumber.java](06-number-based/PerfectNumber.java) checks a positive signed 32-bit integer by summing its positive proper divisors. For example, 6 is perfect because 1 + 2 + 3 = 6. Zero, negative values, and 1 are not perfect. Invalid or extra input is rejected.

```sh
mkdir -p build
javac -d build 06-number-based/PerfectNumber.java
java -cp build PerfectNumber
```

Sample input: `28` (result: `Perfect number`)

### Strong number

[StrongNumber.java](06-number-based/StrongNumber.java) sums the factorials of the decimal digits of a non-negative signed 32-bit integer and compares the sum with the original value. Zero is a Strong number because 0! = 1? This exercise uses the standard digit-factorial definition, so zero is not Strong (0 != 1). Negative and invalid input is rejected.

```sh
mkdir -p build
javac -d build 06-number-based/StrongNumber.java
java -cp build StrongNumber
```

Sample input: `145` (result: `Strong number`)

### Sum of digits

[SumOfDigits.java](06-number-based/SumOfDigits.java) adds the decimal digits of one signed 64-bit integer, ignoring its minus sign. Zero has a digit sum of zero. The calculation safely handles the minimum signed 64-bit value; invalid or extra input is rejected.

```sh
mkdir -p build
javac -d build 06-number-based/SumOfDigits.java
java -cp build SumOfDigits
```

Sample input: `-12345` (result: `15`)

### Product of digits

[ProductOfDigits.java](06-number-based/ProductOfDigits.java) solves the product of digits exercise. It accepts whole-number input and reports invalid input clearly.

```sh
mkdir -p build
javac -d build 06-number-based/ProductOfDigits.java
java -cp build ProductOfDigits
```

Sample input: `1234`

### GCD/HCF

[GcdHcf.java](06-number-based/GcdHcf.java) solves the gcd/hcf exercise. It accepts whole-number input and reports invalid input clearly.

```sh
mkdir -p build
javac -d build 06-number-based/GcdHcf.java
java -cp build GcdHcf
```

Sample input: `48 18`

### LCM

[LcmCalculator.java](06-number-based/LcmCalculator.java) solves the lcm exercise. It accepts whole-number input and reports invalid input clearly.

```sh
mkdir -p build
javac -d build 06-number-based/LcmCalculator.java
java -cp build LcmCalculator
```

Sample input: `12 18`

### Square star pattern

[SquareStarPattern.java](07-pattern-programs/SquareStarPattern.java) prints a square of stars for a size from 1 to 50. Compile with javac and run with java. Sample input: `3`.
### Right triangle star pattern

[RightTrianglePattern.java](07-pattern-programs/RightTrianglePattern.java) prints a growing right triangle for a size from 1 to 50. Compile with javac and run with java. Sample input: `3`.
### Inverted triangle star pattern

[InvertedTrianglePattern.java](07-pattern-programs/InvertedTrianglePattern.java) prints a shrinking inverted triangle for a size from 1 to 50. Compile with javac and run with java. Sample input: `3`.

### Pyramid pattern

[PyramidPattern.java](07-pattern-programs/PyramidPattern.java) prints a centered pyramid of stars. Input size is 1–50.

Sample input: `3`

### Number triangle

[NumberTriangle.java](07-pattern-programs/NumberTriangle.java) prints consecutive numbers in a growing triangle. Input size is 1–50.

Sample input: `3`

### Floyd's triangle

[FloydTriangle.java](07-pattern-programs/FloydTriangle.java) prints consecutive numbers in Floyd triangle rows. Input size is 1–50.

Sample input: `3`

### Pascal triangle

[PascalTriangle.java](07-pattern-programs/PascalTriangle.java) prints Pascal triangle rows for a size from 1 to 20.

Sample input: `5`

### Diamond star pattern

[DiamondPattern.java](07-pattern-programs/DiamondPattern.java) prints a centered diamond for half-height from 1 to 25.

Sample input: `5`

### Add two numbers using a function

[AddTwoNumbersFunction.java](08-functions-methods/AddTwoNumbersFunction.java) adds two signed 32-bit integers in a reusable function.

Sample input: `5`

### maximum using function

[MaximumUsingFunction.java](08-functions-methods/MaximumUsingFunction.java) finds the larger of two signed integers with a helper function.

Sample input: `8 3`

### prime checker function

[PrimeCheckerFunction.java](08-functions-methods/PrimeCheckerFunction.java) checks primality using a reusable helper function.

Sample input: `8 3`

### factorial using function

[FactorialUsingFunction.java](08-functions-methods/FactorialUsingFunction.java) calculates factorial for values from 0 through 20 with a helper function.

Sample input: `8 3`

### Fibonacci using function

[FibonacciUsingFunction.java](08-functions-methods/FibonacciUsingFunction.java) prints a Fibonacci sequence using a function, with a term count from 0 to 93.

Sample input: `8 2`

### Function overloading

[FunctionOverloading.java](08-functions-methods/FunctionOverloading.java) demonstrates overloaded addition for integer and decimal values.

Sample input: `8 2`

### Pass arguments and return values

[PassArgumentsReturnValue.java](08-functions-methods/PassArgumentsReturnValue.java) computes rectangle area by passing dimensions to a function and returning its result.

Sample input: `8 2`

### recursive factorial

[RecursiveFactorial.java](28-recursion-problems/RecursiveFactorial.java) calculates factorial recursively for values from 0 to 20.

Sample input: `5`

### recursive Fibonacci

[RecursiveFibonacci.java](28-recursion-problems/RecursiveFibonacci.java) prints Fibonacci terms with a memoized recursive function for up to 93 terms.

Sample input: `5`

### recursive sum of digits

[RecursiveSum.java](28-recursion-problems/RecursiveSum.java) adds digits recursively and handles the signed 64-bit minimum.

Sample input: `5`

### recursive GCD

[RecursiveGcd.java](28-recursion-problems/RecursiveGcd.java) finds the GCD/HCF of two signed 32-bit numbers using Euclid’s recursive algorithm.

Sample input: `48 18`

### recursive reverse number

[RecursiveReverseNumber.java](28-recursion-problems/RecursiveReverseNumber.java) reverses the digits of a signed 32-bit integer recursively.

Sample input: `48 18`

### Tower of Hanoi

[TowerOfHanoi.java](28-recursion-problems/TowerOfHanoi.java) prints the recursive moves for 1 to 10 disks and reports the move count.

Sample input: `48 18`

### recursive binary search

[RecursiveBinarySearch.java](28-recursion-problems/RecursiveBinarySearch.java) searches a sorted array recursively and reports the matching index or not found.

Sample input: `3`

### array input and display

[ArrayInputDisplay.java](09-one-dimensional-arrays/ArrayInputDisplay.java) reads up to 100 whole numbers and displays them in order.

Sample input: `3`

### sum of array elements

[ArraySum.java](09-one-dimensional-arrays/ArraySum.java) reads up to 100 whole numbers and calculates their sum.

Sample input: `3`

### average of array

[ArrayAverage.java](09-one-dimensional-arrays/ArrayAverage.java) calculates the average of 1 to 100 signed whole numbers.

Sample input: `3 2 4 6`

### largest and smallest array elements

[LargestSmallestArray.java](09-one-dimensional-arrays/LargestSmallestArray.java) finds the minimum and maximum values in the input array.

Sample input: `3 2 4 6`

### second largest array element

[SecondLargestArray.java](09-one-dimensional-arrays/SecondLargestArray.java) finds the second distinct largest value, including for arrays with duplicate or negative values.

Sample input: `3 2 4 6`

### Reverse an array

[ReverseArray.java](09-one-dimensional-arrays/ReverseArray.java) reads an array size from 1 to 100 followed by that many whole numbers, then prints the values in reverse order. A one-element array is supported.

```sh
mkdir -p build
javac -d build 09-one-dimensional-arrays/ReverseArray.java
java -cp build ReverseArray
```

Sample input:

```text
5
1 2 3 4 5
```

Result (after the prompts): `Reversed array: 5 4 3 2 1`

### Count even and odd array elements

[CountEvenOddArray.java](09-one-dimensional-arrays/CountEvenOddArray.java) reads 1 to 100 whole numbers and counts how many are even or odd. Zero and negative numbers are handled using their remainder when divided by two.

```sh
mkdir -p build
javac -d build 09-one-dimensional-arrays/CountEvenOddArray.java
java -cp build CountEvenOddArray
```

Sample input:

```text
6
0 1 2 3 -4 -5
```

Result: `Even count: 3` and `Odd count: 3`

### Search for an array element

[SearchArrayElement.java](09-one-dimensional-arrays/SearchArrayElement.java) reads an array of 1 to 100 whole numbers and then a target value. It uses a linear search and reports the zero-based index of the first match, or `Not found`.

```sh
mkdir -p build
javac -d build 09-one-dimensional-arrays/SearchArrayElement.java
java -cp build SearchArrayElement
```

Sample input:

```text
6
4 8 2 8 -1 0
8
```

Result: `Found at index 1`

### Copy an array

[CopyArray.java](09-one-dimensional-arrays/CopyArray.java) reads 1 to 100 whole numbers, copies each value into a second array, and displays the copy in its original order.

```sh
mkdir -p build
javac -d build 09-one-dimensional-arrays/CopyArray.java
java -cp build CopyArray
```

Sample input:

```text
4
7 -2 7 0
```

Result: `Copied array: 7 -2 7 0`

### Merge two arrays

[MergeArrays.java](09-one-dimensional-arrays/MergeArrays.java) reads two arrays, each with 1 to 100 whole numbers, and copies their values in order into one merged array.

```sh
mkdir -p build
javac -d build 09-one-dimensional-arrays/MergeArrays.java
java -cp build MergeArrays
```

Sample input:

```text
3
1 2 3
2
4 5
```

Result: `Merged array: 1 2 3 4 5`

### Remove duplicate array elements

[RemoveDuplicates.java](09-one-dimensional-arrays/RemoveDuplicates.java) reads 1 to 100 whole numbers and keeps the first occurrence of each value. It preserves the original order of the remaining elements.

```sh
mkdir -p build
javac -d build 09-one-dimensional-arrays/RemoveDuplicates.java
java -cp build RemoveDuplicates
```

Sample input:

```text
6
4 2 4 3 2 3
```

Result: `Array without duplicates: 4 2 3`

## Searching algorithms

### Binary search

[BinarySearch.java](10-searching-algorithms/BinarySearch.java) searches a sorted ascending array of 1 to 100 whole numbers. It repeatedly checks the middle value, reducing the search range by half. The result uses a zero-based index.

```sh
mkdir -p build
javac -d build 10-searching-algorithms/BinarySearch.java
java -cp build BinarySearch
```

Sample input:

```text
6
-5 -1 0 4 8 12
8
```

Result: `Found at index 4`

## Sorting algorithms

### Bubble sort

[BubbleSort.java](11-sorting-algorithms/BubbleSort.java) sorts 1 to 100 whole numbers in ascending order. It compares neighboring values and swaps them when they are out of order; an already sorted pass ends the algorithm early.

```sh
mkdir -p build
javac -d build 11-sorting-algorithms/BubbleSort.java
java -cp build BubbleSort
```

Sample input:

```text
6
5 -1 3 3 0 2
```

Result: `Sorted array: -1 0 2 3 3 5`

### Selection sort

[SelectionSort.java](11-sorting-algorithms/SelectionSort.java) sorts 1 to 100 whole numbers in ascending order. On each pass it selects the smallest remaining value and places it at the beginning of the unsorted portion.

```sh
mkdir -p build
javac -d build 11-sorting-algorithms/SelectionSort.java
java -cp build SelectionSort
```

Sample input:

```text
6
5 -1 3 3 0 2
```

Result: `Sorted array: -1 0 2 3 3 5`

### Insertion sort

[InsertionSort.java](11-sorting-algorithms/InsertionSort.java) sorts 1 to 100 whole numbers in ascending order. It takes each next value and inserts it into its correct position in the already sorted part of the array.

```sh
mkdir -p build
javac -d build 11-sorting-algorithms/InsertionSort.java
java -cp build InsertionSort
```

Sample input:

```text
6
5 -1 3 3 0 2
```

Result: `Sorted array: -1 0 2 3 3 5`

### Merge sort

[MergeSort.java](11-sorting-algorithms/MergeSort.java) sorts 1 to 100 whole numbers in ascending order. It recursively divides the array into halves, sorts them, and merges the sorted halves back together.

```sh
mkdir -p build
javac -d build 11-sorting-algorithms/MergeSort.java
java -cp build MergeSort
```

Sample input:

```text
6
5 -1 3 3 0 2
```

Result: `Sorted array: -1 0 2 3 3 5`

### Quick sort

[QuickSort.java](11-sorting-algorithms/QuickSort.java) sorts 1 to 100 whole numbers in ascending order. It partitions values around a pivot, then recursively sorts the portions on either side.

```sh
mkdir -p build
javac -d build 11-sorting-algorithms/QuickSort.java
java -cp build QuickSort
```

Sample input:

```text
6
5 -1 3 3 0 2
```

Result: `Sorted array: -1 0 2 3 3 5`

## Two-dimensional arrays and matrices

### Input and display a matrix

[MatrixInputDisplay.java](12-two-dimensional-arrays/MatrixInputDisplay.java) reads row and column counts from 1 to 10, then reads and displays the matrix row by row.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/MatrixInputDisplay.java
java -cp build MatrixInputDisplay
```

Sample input:

```text
2 3
1 2 3
4 5 6
```

The displayed matrix is:

```text
1 2 3
4 5 6
```

### Matrix addition

[MatrixAddition.java](12-two-dimensional-arrays/MatrixAddition.java) adds two matrices with the same dimensions. Enter row and column counts from 1 to 10, then enter each matrix row by row.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/MatrixAddition.java
java -cp build MatrixAddition
```

Sample input:

```text
2 2
1 2
3 4
5 6
7 8
```

The sum matrix is:

```text
6 8
10 12
```

### Matrix subtraction

[MatrixSubtraction.java](12-two-dimensional-arrays/MatrixSubtraction.java) subtracts the second matrix from the first. Both matrices use the same row and column counts, each from 1 to 10.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/MatrixSubtraction.java
java -cp build MatrixSubtraction
```

Sample input:

```text
2 2
9 8
7 6
1 2
3 4
```

The difference matrix is:

```text
8 6
4 2
```

### Matrix multiplication

[MatrixMultiplication.java](12-two-dimensional-arrays/MatrixMultiplication.java) multiplies two matrices when the first matrix's column count equals the second matrix's row count. Each dimension must be from 1 to 10.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/MatrixMultiplication.java
java -cp build MatrixMultiplication
```

Sample input:

```text
2 3
1 2 3
4 5 6
3 2
7 8
9 10
11 12
```

The product matrix is:

```text
58 64
139 154
```

### Matrix transpose

[MatrixTranspose.java](12-two-dimensional-arrays/MatrixTranspose.java) reads a matrix with 1 to 10 rows and columns, then displays its transpose by turning each original column into a row.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/MatrixTranspose.java
java -cp build MatrixTranspose
```

Sample input:

```text
2 3
1 2 3
4 5 6
```

The transpose is:

```text
1 4
2 5
3 6
```

### Sum of main diagonal elements

[DiagonalSum.java](12-two-dimensional-arrays/DiagonalSum.java) reads a square matrix of size 1 to 10 and adds the values whose row and column indexes are equal (the main diagonal).

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/DiagonalSum.java
java -cp build DiagonalSum
```

Sample input:

```text
3
1 2 3
4 5 6
7 8 9
```

Result: `Main diagonal sum: 15`

### Check whether a matrix is symmetric

[SymmetricMatrix.java](12-two-dimensional-arrays/SymmetricMatrix.java) reads a square matrix of size 1 to 10 and checks whether each value at row `i`, column `j` equals the value at row `j`, column `i`.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/SymmetricMatrix.java
java -cp build SymmetricMatrix
```

Sample input:

```text
3
1 2 3
2 4 5
3 5 6
```

Result: `Symmetric matrix`

### Find the largest matrix element

[LargestMatrixElement.java](12-two-dimensional-arrays/LargestMatrixElement.java) reads a matrix with 1 to 10 rows and columns and tracks the largest whole number as each value is entered. Negative values are supported.

```sh
mkdir -p build
javac -d build 12-two-dimensional-arrays/LargestMatrixElement.java
java -cp build LargestMatrixElement
```

Sample input:

```text
2 3
-5 2 7
0 11 4
```

Result: `Largest matrix element: 11`

## String programs

### Read and display a string

[ReadDisplayString.java](13-string-programs/ReadDisplayString.java) reads a complete line, including spaces, and displays it. An empty line is accepted.

```sh
mkdir -p build
javac -d build 13-string-programs/ReadDisplayString.java
java -cp build ReadDisplayString
```

Sample input:

```text
Hello, Java and C++!
```

Result: `You entered: Hello, Java and C++!`

### Find the length of a string

[StringLength.java](13-string-programs/StringLength.java) reads a full line of text and prints its length, including spaces. An empty line has length zero.

```sh
mkdir -p build
javac -d build 13-string-programs/StringLength.java
java -cp build StringLength
```

Sample input: `Hello world`

Result: `String length: 11`

### Reverse a string

[ReverseString.java](13-string-programs/ReverseString.java) reads a full line, including spaces, and prints its characters in reverse order. An empty line remains empty.

```sh
mkdir -p build
javac -d build 13-string-programs/ReverseString.java
java -cp build ReverseString
```

Sample input: `A man`

Result: `Reversed string: nam A`

### Check for a palindrome string

[PalindromeString.java](13-string-programs/PalindromeString.java) checks whether a line reads the same forward and backward. It ignores spaces, punctuation, and letter case; this beginner example compares ASCII letters and digits.

```sh
mkdir -p build
javac -d build 13-string-programs/PalindromeString.java
java -cp build PalindromeString
```

Sample input: `A man, a plan, a canal: Panama!`

Result: `Palindrome`

### Count vowels and consonants

[CountVowelsConsonants.java](13-string-programs/CountVowelsConsonants.java) counts ASCII English letters in a line, treating uppercase and lowercase equally. Spaces, punctuation, and digits are ignored; `a`, `e`, `i`, `o`, and `u` are vowels, while other letters are consonants.

```sh
mkdir -p build
javac -d build 13-string-programs/CountVowelsConsonants.java
java -cp build CountVowelsConsonants
```

Sample input: `Hello, World! 123`

Result: `Vowels: 3` and `Consonants: 7`

### Count words in a string

[CountWords.java](13-string-programs/CountWords.java) counts whitespace-separated words in a full line. Multiple spaces do not add extra words, and an empty or whitespace-only line has a count of zero.

```sh
mkdir -p build
javac -d build 13-string-programs/CountWords.java
java -cp build CountWords
```

Sample input: `Hello, world! from Java`

Result: `Word count: 4`

### Convert text to uppercase and lowercase

[ChangeCase.java](13-string-programs/ChangeCase.java) reads a full line and displays uppercase and lowercase versions. This beginner example converts ASCII English letters and leaves spaces, digits, and punctuation unchanged.

```sh
mkdir -p build
javac -d build 13-string-programs/ChangeCase.java
java -cp build ChangeCase
```

Sample input: `Java 101!`

Result: `Uppercase: JAVA 101!` and `Lowercase: java 101!`

### Compare two strings

[CompareStrings.java](13-string-programs/CompareStrings.java) reads two complete lines and compares them lexicographically, including spaces and letter case. It reports whether they are equal or which comes first.

```sh
mkdir -p build
javac -d build 13-string-programs/CompareStrings.java
java -cp build CompareStrings
```

Sample input:

```text
apple
banana
```

Result: `First string comes before the second`

### Concatenate two strings

[ConcatenateStrings.java](13-string-programs/ConcatenateStrings.java) reads two complete lines and joins them in order. It does not add a separator, so include spaces in either input line when needed.

```sh
mkdir -p build
javac -d build 13-string-programs/ConcatenateStrings.java
java -cp build ConcatenateStrings
```

Sample input:

```text
Good 
morning
```

Result: `Concatenated string: Good morning`

### Character frequency

[CharacterFrequency.java](13-string-programs/CharacterFrequency.java) counts each distinct character in a full line, preserving the order of its first appearance. Counting is case-sensitive; spaces are shown as `(space)`. An empty line has no character entries.

```sh
mkdir -p build
javac -d build 13-string-programs/CharacterFrequency.java
java -cp build CharacterFrequency
```

Sample input: `banana`

Result: `b: 1`, `a: 3`, and `n: 2`

### Remove spaces from a string

[RemoveSpaces.java](13-string-programs/RemoveSpaces.java) removes ordinary space characters from a full line while preserving all other characters and their order.

```sh
mkdir -p build
javac -d build 13-string-programs/RemoveSpaces.java
java -cp build RemoveSpaces
```

Sample input: `a b  c`

Result: `Without spaces: abc`

### Find duplicate characters

[DuplicateCharacters.java](13-string-programs/DuplicateCharacters.java) lists each character that appears more than once, with its count. Results follow the order of first appearance; matching is case-sensitive, and spaces are labeled `(space)`.

```sh
mkdir -p build
javac -d build 13-string-programs/DuplicateCharacters.java
java -cp build DuplicateCharacters
```

Sample input: `banana`

Result: `a: 3` and `n: 2`

## Structures and classes

### Student information

[StudentInformation.java](14-structures-classes/StudentInformation.java) stores a student's name, positive roll number, and positive age in a `Student` class, then displays the record. Names can contain spaces.

```sh
mkdir -p build
javac -d build 14-structures-classes/StudentInformation.java
java -cp build StudentInformation
```

Sample input:

```text
Prabin Poudel
27
20
```

The program displays the name, roll number, and age.

### Employee information

[EmployeeInformation.java](14-structures-classes/EmployeeInformation.java) stores an employee's name, positive ID, and non-negative monthly salary in an `Employee` class, then displays the record. Names can contain spaces.

```sh
mkdir -p build
javac -d build 14-structures-classes/EmployeeInformation.java
java -cp build EmployeeInformation
```

Sample input:

```text
Ada Lovelace
102
55000.50
```

The salary is displayed to two decimal places.

### Book information

[BookInformation.java](14-structures-classes/BookInformation.java) stores a book's title, author, ISBN, and positive page count in a `Book` class, then displays the record. The ISBN is kept as text so leading zeroes are preserved.

```sh
mkdir -p build
javac -d build 14-structures-classes/BookInformation.java
java -cp build BookInformation
```

Sample input:

```text
The Hobbit
J. R. R. Tolkien
9780547928227
310
```

The program displays all four fields.

### Multiple student records

[MultipleStudentRecords.java](14-structures-classes/MultipleStudentRecords.java) stores and displays 1–100 student records in an array of `Student` objects. Each name may contain spaces; roll numbers and ages must be positive whole numbers.

```sh
mkdir -p build
javac -d build 14-structures-classes/MultipleStudentRecords.java
java -cp build MultipleStudentRecords
```

Sample input:

```text
2
Ada Lovelace
101
36
Grace Hopper
102
85
```

The program displays both complete student records.

### Calculate student results using records

[StudentResultFromRecords.java](14-structures-classes/StudentResultFromRecords.java) stores 1–100 students in an array of `StudentRecord` objects. For each student, enter a name, positive roll number, and marks from 0 to 100 in three subjects. It displays total, average, and Pass when every subject is at least 40; otherwise it displays Fail.

```sh
mkdir -p build
javac -d build 14-structures-classes/StudentResultFromRecords.java
java -cp build StudentResultFromRecords
```

Sample input:

```text
2
Ada Lovelace
101
90
85
95
Grace Hopper
102
70
35
88
```

The first student passes with an average of 90.00%; the second fails because one subject is below 40.

## Basic OOP

### Create a Student class

[StudentClass.java](15-basic-oop/StudentClass.java) creates a `Student` object, stores its name, positive roll number, and positive age, then calls a method to display its details. Names may contain spaces.

```sh
mkdir -p build
javac -d build 15-basic-oop/StudentClass.java
java -cp build StudentClass
```

Sample input:

```text
Ada Lovelace
101
36
```

The program displays the student's name, roll number, and age.

### Create an Employee class

[EmployeeClass.java](15-basic-oop/EmployeeClass.java) creates an `Employee` object with a name, positive ID, and finite non-negative monthly salary. Its methods calculate annual salary and display the details. Names may contain spaces.

```sh
mkdir -p build
javac -d build 15-basic-oop/EmployeeClass.java
java -cp build EmployeeClass
```

Sample input:

```text
Ada Lovelace
102
55000.50
```

The annual salary is displayed as 660006.00.

### Create a Rectangle class

[RectangleClass.java](15-basic-oop/RectangleClass.java) stores a rectangle's non-negative length and width in a `Rectangle` object. Its methods calculate area and perimeter; results are displayed to two decimal places.

```sh
mkdir -p build
javac -d build 15-basic-oop/RectangleClass.java
java -cp build RectangleClass
```

Sample input: `5 3`

Result: area `15.00`, perimeter `16.00`.

### Create a BankAccount class

[BankAccountClass.java](15-basic-oop/BankAccountClass.java) creates a simple `BankAccount` object with a holder, account number, and starting balance. Its methods deposit money and decline a withdrawal that exceeds the balance. Enter finite, non-negative amounts.

```sh
mkdir -p build
javac -d build 15-basic-oop/BankAccountClass.java
java -cp build BankAccountClass
```

Sample input:

```text
Ada Lovelace
001234
1000
250
400
```

The balance is 1250.00 before withdrawal and 850.00 afterward.

### Object creation and method calling

[ObjectMethodCalling.java](15-basic-oop/ObjectMethodCalling.java) creates a `Greeter` object, sets its name, and calls the object's `greet` method.

```sh
mkdir -p build
javac -d build 15-basic-oop/ObjectMethodCalling.java
java -cp build ObjectMethodCalling
```

Sample input: `Ada Lovelace`

Result: `Hello, Ada Lovelace!`

### Constructor example

[ConstructorExample.java](15-basic-oop/ConstructorExample.java) demonstrates a no-argument constructor. It assigns default values to a `Student` object when the object is created, then displays them.

```sh
mkdir -p build
javac -d build 15-basic-oop/ConstructorExample.java
java -cp build ConstructorExample
```

No input is required. The default name is `New Student`, and the default roll number is `1`.

### Parameterized constructor

[ParameterizedConstructor.java](15-basic-oop/ParameterizedConstructor.java) passes a student's name and positive roll number to a `Student` constructor when creating the object, then displays the stored values.

```sh
mkdir -p build
javac -d build 15-basic-oop/ParameterizedConstructor.java
java -cp build ParameterizedConstructor
```

Sample input:

```text
Grace Hopper
102
```

The program displays the name and roll number.

### Constructor overloading

[ConstructorOverloading.java](15-basic-oop/ConstructorOverloading.java) defines two `Student` constructors: one uses default values, and another accepts a name and roll number. The program creates and displays one object with each constructor.

```sh
mkdir -p build
javac -d build 15-basic-oop/ConstructorOverloading.java
java -cp build ConstructorOverloading
```

No input is required. The output shows both the default student and Grace Hopper.

## Encapsulation

### Private variables with getter and setter

[PrivateVariables.java](16-encapsulation/PrivateVariables.java) keeps a student's name and age private. Setter methods validate values, and getter methods provide read access.

```sh
mkdir -p build
javac -d build 16-encapsulation/PrivateVariables.java
java -cp build PrivateVariables
```

Sample input:

```text
Ada Lovelace
36
```

The program displays the validated name and age.

### Bank account balance management

[BankAccountBalance.java](16-encapsulation/BankAccountBalance.java) protects the balance in a private field. Deposit and withdrawal methods validate transactions; a withdrawal above the available balance is declined.

```sh
mkdir -p build
javac -d build 16-encapsulation/BankAccountBalance.java
java -cp build BankAccountBalance
```

Sample input: `1000 250 400`

Result: `Balance: 850.00`. An oversized withdrawal leaves the deposited balance unchanged.

### Student marks validation

[StudentMarksValidation.java](16-encapsulation/StudentMarksValidation.java) stores three subject marks privately. The setter accepts only whole-number marks from 0 to 100; getters display accepted values, and the program calculates their average.

```sh
mkdir -p build
javac -d build 16-encapsulation/StudentMarksValidation.java
java -cp build StudentMarksValidation
```

Sample input: `85 90 78`

The average is `84.33`. Values below 0 or above 100 are rejected.

## Inheritance

### Person to Student

[PersonStudentInheritance.java](17-inheritance/PersonStudentInheritance.java) defines a `Person` base class and a `Student` subclass. The student inherits name and age, adds a roll number, and displays inherited and student-specific details.

```sh
mkdir -p build
javac -d build 17-inheritance/PersonStudentInheritance.java
java -cp build PersonStudentInheritance
```

Sample input:

```text
Ada Lovelace
36
101
```

The output includes the student's name, age, and roll number.

### Person to Employee inheritance
`PersonEmployeeInheritance.java` extends `Person` with employee ID and salary.
```sh
javac 17-inheritance/PersonEmployeeInheritance.java && java -cp 17-inheritance PersonEmployeeInheritance
```
Input name, age, ID, then monthly salary.

### Shape to Circle/Rectangle inheritance
`ShapeCircleRectangle.java` uses an abstract `Shape` base and derived `Circle` and `Rectangle` classes to calculate areas.
```sh
javac 17-inheritance/ShapeCircleRectangle.java && java -cp 17-inheritance ShapeCircleRectangle
```
Enter radius, then rectangle length and width.

### Vehicle to Car/Bike inheritance
`VehicleCarBike.java` shares brand and speed in a base class; `Car` adds seats and `Bike` adds gears.
```sh
javac 17-inheritance/VehicleCarBike.java && java -cp 17-inheritance VehicleCarBike
```
Enter car brand, speed, seats, then bike brand, speed, gears.

### Single inheritance
`SingleInheritance.java` demonstrates one subclass (`Dog`) inheriting from one base class (`Animal`).
```sh
javac 17-inheritance/SingleInheritance.java && java -cp 17-inheritance SingleInheritance
```
Enter an animal name and breed.

### Multilevel inheritance
`MultilevelInheritance.java` demonstrates `Person` → `Employee` → `Manager`.
```sh
javac 17-inheritance/MultilevelInheritance.java && java -cp 17-inheritance MultilevelInheritance
```
Enter name, positive ID, and department.

### Hierarchical inheritance
`HierarchicalInheritance.java` gives `Student` and `Teacher` the same `Person` base class.
```sh
javac 17-inheritance/HierarchicalInheritance.java && java -cp 17-inheritance HierarchicalInheritance
```
Enter student name, roll, teacher name, and subject on separate lines.

### Interface-based inheritance equivalent in Java
[InterfaceBasedInheritance.java](17-inheritance/InterfaceBasedInheritance.java) defines a `MeasurableShape` interface and implements it in a `Circle` class, demonstrating Java's interface-based alternative to multiple inheritance.
```sh
mkdir -p build
javac -d build 17-inheritance/InterfaceBasedInheritance.java
java -cp build InterfaceBasedInheritance
```
Sample input: `2`; result: `Circle area: 12.57`. Negative and non-finite radii are rejected.

## Polymorphism

### Method overloading
[MethodOverloading.java](18-polymorphism/MethodOverloading.java) overloads `area`: one method accepts a circle radius, and another accepts rectangle length and width.
```sh
mkdir -p build
javac -d build 18-polymorphism/MethodOverloading.java
java -cp build MethodOverloading
```
Sample input: `2 5 3`; areas are `12.57` and `15.00`. Negative or non-finite dimensions are rejected.

### Method overriding
[MethodOverriding.java](18-polymorphism/MethodOverriding.java) overrides `Animal.makeSound()` in `Dog`. Calling the method through an `Animal` reference demonstrates runtime method dispatch.
```sh
mkdir -p build
javac -d build 18-polymorphism/MethodOverriding.java
java -cp build MethodOverriding
```
No input is required. The base object prints `Animal makes a sound.`, and the overridden call prints `Dog says: Woof!`.

### Runtime polymorphism
[RuntimePolymorphism.java](18-polymorphism/RuntimePolymorphism.java) stores `Circle` and `Rectangle` objects in a `Shape` array. Each object's overridden `area()` method is selected at runtime.
```sh
mkdir -p build
javac -d build 18-polymorphism/RuntimePolymorphism.java
java -cp build RuntimePolymorphism
```
Enter a non-negative circle radius, rectangle length, and width. For input `2 4 3`, the areas are `12.57` and `12.00`. Zero dimensions are accepted; negative, non-finite, or extra input is rejected.

## Abstraction

### Abstract Employee class
[AbstractEmployee.java](19-abstraction/AbstractEmployee.java) defines an abstract `Employee` with an abstract monthly-pay method. `SalariedEmployee` implements that method, and the base class displays its result.
```sh
mkdir -p build
javac -d build 19-abstraction/AbstractEmployee.java
java -cp build AbstractEmployee
```
Enter a non-empty employee name and a finite, non-negative monthly salary. Example input: `Ada Lovelace` then `3500`; output: `Ada Lovelace's monthly pay: 3500.00`. Zero salary is accepted.

## Complex number addition

### Add two complex numbers
[ComplexNumberAddition.java](20-operator-overloading/ComplexNumberAddition.java) adds real and imaginary parts with an `add` method. Java does not allow user-defined overloading of the `+` operator, so the method provides the equivalent operation.
```sh
mkdir -p build
javac -d build 20-operator-overloading/ComplexNumberAddition.java
java -cp build ComplexNumberAddition
```
Enter real and imaginary parts for both numbers. Input `3 2 1 -5` produces `4.00 - 3.00i`. Zero and negative parts are allowed; non-finite or extra input is rejected.

## Exception handling

### Divide-by-zero handling
[DivideByZero.java](21-exception-handling/DivideByZero.java) reads a dividend and divisor, then catches an `ArithmeticException` when the divisor is zero.
```sh
mkdir -p build
javac -d build 21-exception-handling/DivideByZero.java
java -cp build DivideByZero
```
Input `12 3` prints `Result: 4.00`; input `12 0` prints a clear error. Finite decimal and negative values are accepted, but extra input is rejected.

### Invalid age exception
[InvalidAgeException.java](21-exception-handling/InvalidAgeException.java) throws and catches an `IllegalArgumentException` when an age is outside the accepted 0 to 130 range.
```sh
mkdir -p build
javac -d build 21-exception-handling/InvalidAgeException.java
java -cp build InvalidAgeException
```
Input `20` prints `Age accepted: 20`; `0` is also valid, while negative ages and ages above 130 produce an error.

### Invalid input handling
[InvalidInputHandling.java](21-exception-handling/InvalidInputHandling.java) catches `InputMismatchException` when the user does not enter exactly two whole numbers.
```sh
mkdir -p build
javac -d build 21-exception-handling/InvalidInputHandling.java
java -cp build InvalidInputHandling
```
Input `12 -5` prints `Sum: 7`. Decimal, non-numeric, missing, or extra values produce a clear message.

### Multiple catch blocks
[MultipleCatchBlocks.java](21-exception-handling/MultipleCatchBlocks.java) demonstrates separate handlers for malformed numbers (`NumberFormatException`) and arithmetic errors such as division by zero.
```sh
mkdir -p build
javac -d build 21-exception-handling/MultipleCatchBlocks.java
java -cp build MultipleCatchBlocks
```
Input `12 3` prints `Result: 4.00`. Input `12 0` reports division by zero, and non-numeric or extra input is rejected.

### Custom exception
[CustomException.java](21-exception-handling/CustomException.java) defines a checked `InvalidAgeException` and throws it when an age is outside the allowed range.
```sh
mkdir -p build
javac -d build 21-exception-handling/CustomException.java
java -cp build CustomException
```
Input `18` prints `Valid age: 18`; ages below 0 or above 130 are rejected with the custom exception message.

## File handling

### Create a file
[CreateFile.java](22-file-handling/CreateFile.java) creates an empty `practice-output.txt` in the current working directory. It reports if that file already exists and catches file-system errors.
```sh
mkdir -p build
javac -d build 22-file-handling/CreateFile.java
java -cp build CreateFile
```
No input is required. Run the command from a directory where you want the file created.

### Write data to a file
[WriteDataToFile.java](22-file-handling/WriteDataToFile.java) reads one line and saves it as UTF-8 text in `practice_data.txt` in the current working directory. Running it again replaces that file's contents.
```sh
mkdir -p build
javac -d build 22-file-handling/WriteDataToFile.java
java -cp build WriteDataToFile
```
Sample input: `Hello from Java`; the same text is written to the file. An empty line is allowed.

### Read data from a file
[ReadDataFromFile.java](22-file-handling/ReadDataFromFile.java) reads and prints each UTF-8 line from `practice_data.txt` in the current working directory. It reports an error if the file is missing and handles empty files.
```sh
mkdir -p build
javac -d build 22-file-handling/ReadDataFromFile.java
java -cp build ReadDataFromFile
```
Create the file first with the write-data example. No input is required.

### Append data
[AppendDataToFile.java](22-file-handling/AppendDataToFile.java) appends one UTF-8 line to `practice_data.txt`; if the file does not exist, it is created.
```sh
mkdir -p build
javac -d build 22-file-handling/AppendDataToFile.java
java -cp build AppendDataToFile
```
Enter one line to append. An empty line is allowed, and existing content is preserved.

### Store student records
[StoreStudentRecords.java](22-file-handling/StoreStudentRecords.java) collects 1 to 100 students and writes each name and mark to `student_records.txt` as a comma-separated line. It validates all input before saving.
```sh
mkdir -p build
javac -d build 22-file-handling/StoreStudentRecords.java
java -cp build StoreStudentRecords
```
For example, enter `2`, then `Asha Rai`, `85`, `Ben`, and `92`. Names must be non-empty and cannot contain commas; marks must be from 0 to 100.

### Search records from a file
[SearchStudentRecords.java](22-file-handling/SearchStudentRecords.java) searches `student_records.txt` for an exact student name and displays every matching record.
```sh
mkdir -p build
javac -d build 22-file-handling/SearchStudentRecords.java
java -cp build SearchStudentRecords
```
Create the file with the student-record example first. Enter a name such as `Asha Rai`; names are matched exactly, including case.

### Update a record
[UpdateStudentRecord.java](22-file-handling/UpdateStudentRecord.java) finds the first exact name match in `student_records.txt` and replaces that student's marks. Invalid input and missing names leave the file unchanged.
```sh
mkdir -p build
javac -d build 22-file-handling/UpdateStudentRecord.java
java -cp build UpdateStudentRecord
```
Create the records file first. Enter a student name, then new marks from 0 to 100.


### Delete a record
[DeleteStudentRecord.java](22-file-handling/DeleteStudentRecord.java) removes the first record whose student name exactly matches the input. If the name is missing or the input is invalid, the records file is left unchanged.
```sh
mkdir -p build
javac -d build 22-file-handling/DeleteStudentRecord.java
java -cp build DeleteStudentRecord
```
Create `student_records.txt` with the student-record example first. Enter one exact student name, such as `Asha Rai`; the program removes that student's record and keeps all other lines.

## Dynamic memory and collections

### Store, search, and delete students
[StudentRecordsCollection.java](24-dynamic-memory-collections/StudentRecordsCollection.java) uses an `ArrayList` to add, list, find, and remove student records while the program runs. The records are kept in memory and are cleared when the program exits.
```sh
mkdir -p build
javac -d build 24-dynamic-memory-collections/StudentRecordsCollection.java
java -cp build StudentRecordsCollection
```
Choose `1` to enter a name and marks, `2` to list records, `3` to search by exact name, `4` to delete the first exact name match, or `0` to exit. Marks must be from 0 to 100.

### Sort student objects
[SortStudentObjects.java](24-dynamic-memory-collections/SortStudentObjects.java) stores student objects in an `ArrayList` and sorts them by marks from lowest to highest, then by name for equal marks.
```sh
mkdir -p build
javac -d build 24-dynamic-memory-collections/SortStudentObjects.java
java -cp build SortStudentObjects
```
Enter a count from 0 to 100, then one name and mark (0 to 100) per student. For example, `2`, `Asha`, `85`, `Ben`, `70` prints Ben before Asha.

## Stack

### Stack using an array
[ArrayStack.java](25-stack/ArrayStack.java) implements a last-in, first-out stack with a fixed capacity of five integers. It reports full and empty stack operations.
```sh
mkdir -p build
javac -d build 25-stack/ArrayStack.java
java -cp build ArrayStack
```
Choose `1` to push an integer, `2` to pop the top item, `3` to display from top to bottom, or `0` to exit.

### Stack using a linked list
[LinkedListStack.java](25-stack/LinkedListStack.java) implements a last-in, first-out stack with linked nodes, so it grows as values are pushed instead of using a fixed-size array.
```sh
mkdir -p build
javac -d build 25-stack/LinkedListStack.java
java -cp build LinkedListStack
```
Choose `1` to push an integer, `2` to pop the top item, `3` to display from top to bottom, or `0` to exit. Popping an empty stack is handled with a message.

### Balanced parentheses
[BalancedParentheses.java](25-stack/BalancedParentheses.java) uses a character stack to check matching `()`, `[]`, and `{}` pairs. Other expression characters are ignored.
```sh
mkdir -p build
javac -d build 25-stack/BalancedParentheses.java
java -cp build BalancedParentheses
```
Enter one expression on a line. For example, `{a + [b * (c + d)]}` is balanced, while `([)]` is not.

### Infix to postfix conversion
[InfixToPostfix.java](25-stack/InfixToPostfix.java) converts expressions with letters or numbers, parentheses, and binary `+`, `-`, `*`, `/`, and `^` operators. Exponentiation is right-associative; unary operators are not supported.
```sh
mkdir -p build
javac -d build 25-stack/InfixToPostfix.java
java -cp build InfixToPostfix
```
Enter one expression on a line. For example, `a+b*(c-d)` becomes `a b c d - * +`; malformed expressions are rejected.

### Postfix evaluation
[EvaluatePostfix.java](25-stack/EvaluatePostfix.java) evaluates a space-separated postfix expression with numeric operands and the binary `+`, `-`, `*`, and `/` operators. Division by zero and malformed expressions are rejected.
```sh
mkdir -p build
javac -d build 25-stack/EvaluatePostfix.java
java -cp build EvaluatePostfix
```
For example, `12 3 4 * +` prints `Result: 24.0`. Enter one expression on a line.

## Queue

### Queue using an array
[ArrayQueue.java](26-queue/ArrayQueue.java) implements a first-in, first-out queue with a fixed linear array of five integers. Dequeued positions are reused after the queue becomes empty; this simple linear queue does not wrap around.
```sh
mkdir -p build
javac -d build 26-queue/ArrayQueue.java
java -cp build ArrayQueue
```
Choose `1` to enqueue an integer, `2` to dequeue from the front, `3` to display from front to rear, or `0` to exit.

### Queue using a linked list
[LinkedListQueue.java](26-queue/LinkedListQueue.java) implements a first-in, first-out queue with linked nodes. It grows as items are enqueued and releases each node when it is dequeued.
```sh
mkdir -p build
javac -d build 26-queue/LinkedListQueue.java
java -cp build LinkedListQueue
```
Choose `1` to enqueue an integer, `2` to dequeue from the front, `3` to display from front to rear, or `0` to exit.

### Circular queue
[CircularQueue.java](26-queue/CircularQueue.java) stores up to five integers in a circular array, reusing positions as items leave the front.
```sh
mkdir -p build
javac -d build 26-queue/CircularQueue.java
java -cp build CircularQueue
```
Choose `1` to enqueue, `2` to dequeue, `3` to display from front to rear, or `0` to exit. Enqueuing to a full queue and dequeuing from an empty queue are handled.

### Priority queue
[PriorityQueueExample.java](26-queue/PriorityQueueExample.java) uses Java's `PriorityQueue` to process the largest integer priority first. The displayed order is made from a copy, so viewing it does not change the queue.
```sh
mkdir -p build
javac -d build 26-queue/PriorityQueueExample.java
java -cp build PriorityQueueExample
```
Choose `1` to add an integer priority, `2` to remove the highest priority, `3` to display priorities from highest to lowest, or `0` to exit.

## Linked lists

### Singly linked list
[SinglyLinkedList.java](27-linked-lists/SinglyLinkedList.java) creates nodes that each store an integer and a link to the next node, then traverses the list to display it.
```sh
mkdir -p build
javac -d build 27-linked-lists/SinglyLinkedList.java
java -cp build SinglyLinkedList
```
Enter a count from 0 to 100, then one integer per line. A count of zero displays an empty list.

### Insert at the beginning or end
[InsertLinkedListNodes.java](27-linked-lists/InsertLinkedListNodes.java) inserts integer nodes at either end of a singly linked list and displays the list.
```sh
mkdir -p build
javac -d build 27-linked-lists/InsertLinkedListNodes.java
java -cp build InsertLinkedListNodes
```
Choose `1` to insert at the beginning, `2` to insert at the end, `3` to display, or `0` to exit.

### Delete a node
[DeleteLinkedListNode.java](27-linked-lists/DeleteLinkedListNode.java) removes the first node with a matching integer value from a singly linked list and displays the remaining nodes.
```sh
mkdir -p build
javac -d build 27-linked-lists/DeleteLinkedListNode.java
java -cp build DeleteLinkedListNode
```
Enter a count, that many integer values, and the target value. A missing target leaves the list unchanged.

### Search for a node
[SearchLinkedListNode.java](27-linked-lists/SearchLinkedListNode.java) traverses a singly linked list and reports the 1-based position of the first matching integer.
```sh
mkdir -p build
javac -d build 27-linked-lists/SearchLinkedListNode.java
java -cp build SearchLinkedListNode
```
Enter a count, that many integer values, and the target value. The program reports when no node matches.

### Reverse a linked list
[ReverseLinkedList.java](27-linked-lists/ReverseLinkedList.java) reverses a singly linked list by changing each node's next link, then displays the new order.
```sh
mkdir -p build
javac -d build 27-linked-lists/ReverseLinkedList.java
java -cp build ReverseLinkedList
```
Enter a count from 0 to 100, then one integer per line. The original first value becomes the last value.

### Doubly linked list
[DoublyLinkedList.java](27-linked-lists/DoublyLinkedList.java) links each integer node to both its previous and next node, then traverses the list in both directions.
```sh
mkdir -p build
javac -d build 27-linked-lists/DoublyLinkedList.java
java -cp build DoublyLinkedList
```
Enter a count from 0 to 100, then one integer per line. The output shows the forward and backward order.

### Circular linked list
[CircularLinkedList.java](27-linked-lists/CircularLinkedList.java) links the final node back to the head and displays exactly one full traversal, avoiding an endless loop.
```sh
mkdir -p build
javac -d build 27-linked-lists/CircularLinkedList.java
java -cp build CircularLinkedList
```
Enter a count from 0 to 100, then one integer per line. A count of zero displays an empty list.

## Trees

### Binary tree in an array
[BinaryTreeArray.java](29-trees/BinaryTreeArray.java) stores a complete binary tree in an array. For index `i`, the children are at `2 * i + 1` and `2 * i + 2` when those positions exist.
```sh
mkdir -p build
javac -d build 29-trees/BinaryTreeArray.java
java -cp build BinaryTreeArray
```
Enter a count from 0 to 100 and that many integer node values in level order. The program displays each node and its children.

### Binary search tree
[BinarySearchTree.java](29-trees/BinarySearchTree.java) arranges input integers so smaller values go left and larger values go right, then uses an in-order traversal to display the sorted values. Duplicate values are ignored.
```sh
mkdir -p build
javac -d build 29-trees/BinarySearchTree.java
java -cp build BinarySearchTree
```
Enter a count from 0 to 100, then that many integer values.

### Insert into a binary search tree
[InsertIntoBst.java](29-trees/InsertIntoBst.java) builds a BST from initial values, inserts one new value in the correct position, and displays the in-order result. Duplicate values are not added.
```sh
mkdir -p build
javac -d build 29-trees/InsertIntoBst.java
java -cp build InsertIntoBst
```
Enter an initial count from 0 to 100, its integer values, then the value to insert.

### Search a binary search tree
[SearchBst.java](29-trees/SearchBst.java) searches a BST recursively, choosing the left or right subtree using the node value.
```sh
mkdir -p build
javac -d build 29-trees/SearchBst.java
java -cp build SearchBst
```
Enter a count from 0 to 100, the tree's integer values, and the target value.

### Delete from a binary search tree
[DeleteFromBst.java](29-trees/DeleteFromBst.java) removes a value from a BST, handling leaf nodes, nodes with one child, and nodes with two children.
```sh
mkdir -p build
javac -d build 29-trees/DeleteFromBst.java
java -cp build DeleteFromBst
```
Enter a count from 0 to 100, the tree's integer values, and the target value to remove.

### In-order traversal
[InorderTraversal.java](29-trees/InorderTraversal.java) recursively visits the left child, current node, then right child of a complete binary tree stored in level-order array form.
```sh
mkdir -p build
javac -d build 29-trees/InorderTraversal.java
java -cp build InorderTraversal
```
Enter a count from 0 to 100 and that many node values in level order.

### Pre-order traversal
[PreorderTraversal.java](29-trees/PreorderTraversal.java) recursively visits the current node, then its left child and right child in a complete binary tree stored in level-order array form.
```sh
mkdir -p build
javac -d build 29-trees/PreorderTraversal.java
java -cp build PreorderTraversal
```
Enter a count from 0 to 100 and that many node values in level order.

### Post-order traversal
[PostorderTraversal.java](29-trees/PostorderTraversal.java) recursively visits the left child, right child, then current node of a complete binary tree stored in level-order array form.
```sh
mkdir -p build
javac -d build 29-trees/PostorderTraversal.java
java -cp build PostorderTraversal
```
Enter a count from 0 to 100 and that many node values in level order.

## Graphs

### Graph representation
[GraphRepresentation.java](30-graphs/GraphRepresentation.java) represents an undirected graph as numbered vertices and a list of endpoint pairs (an edge list).
```sh
mkdir -p build
javac -d build 30-graphs/GraphRepresentation.java
java -cp build GraphRepresentation
```
Enter a vertex count from 0 to 100, an edge count from 0 to 10000, then one pair of vertex numbers per edge. Vertices are numbered from 0; a graph with no vertices must have no edges.

### Adjacency matrix
[AdjacencyMatrix.java](30-graphs/AdjacencyMatrix.java) stores an undirected graph in a square matrix; a 1 marks an edge and a 0 means no edge.
```sh
mkdir -p build && javac -d build 30-graphs/AdjacencyMatrix.java
java -cp build AdjacencyMatrix
```
Enter vertex and edge counts, then endpoint pairs. Vertices are numbered from 0.

### Adjacency list
[AdjacencyList.java](30-graphs/AdjacencyList.java) stores each vertex's neighbors in a list for an undirected graph.
```sh
mkdir -p build && javac -d build 30-graphs/AdjacencyList.java
java -cp build AdjacencyList
```
Enter vertex and edge counts, then endpoint pairs. Vertices are numbered from 0.

### Breadth-first search
[BreadthFirstSearch.java](30-graphs/BreadthFirstSearch.java) explores an undirected graph level by level from a chosen start vertex using a queue. Unreachable vertices are omitted.
```sh
mkdir -p build && javac -d build 30-graphs/BreadthFirstSearch.java
java -cp build BreadthFirstSearch
```
Enter vertex/edge counts, edge pairs, then a valid start vertex. Vertices are numbered from 0.

### Depth-first search
[DepthFirstSearch.java](30-graphs/DepthFirstSearch.java) recursively explores an undirected graph from a start vertex; unreachable vertices are omitted.
```sh
mkdir -p build && javac -d build 30-graphs/DepthFirstSearch.java
java -cp build DepthFirstSearch
```
Enter vertex/edge counts, endpoint pairs, and a valid start vertex (vertices are numbered from 0).

## Multithreading

### Create a thread
[CreateThread.java](33-multithreading/CreateThread.java) starts a worker thread, waits for it to finish with `join`, then exits the main thread.
```sh
mkdir -p build && javac -d build 33-multithreading/CreateThread.java
java -cp build CreateThread
```

### Multiple threads
[MultipleThreads.java](33-multithreading/MultipleThreads.java) starts three worker threads and joins each one before the main thread finishes. Worker output order may vary.
```sh
mkdir -p build && javac -d build 33-multithreading/MultipleThreads.java
java -cp build MultipleThreads
```

### Thread synchronization
[ThreadSynchronization.java](33-multithreading/ThreadSynchronization.java) uses a synchronized method to protect a shared counter while four threads increment it.
```sh
mkdir -p build && javac -d build 33-multithreading/ThreadSynchronization.java
java -cp build ThreadSynchronization
```
The expected final counter is 40000.

### Producer-consumer
[ProducerConsumer.java](33-multithreading/ProducerConsumer.java) demonstrates one producer and one consumer sharing a bounded queue. `wait` and `notifyAll` coordinate access; output ordering can vary.
```sh
mkdir -p build && javac -d build 33-multithreading/ProducerConsumer.java
java -cp build ProducerConsumer
```
The producer sends five values followed by a stop marker.

## Small projects

### Student management system
[StudentManagementSystem.java](36-projects/StudentManagementSystem.java) is a menu-driven in-memory program to add, list, search, and delete student records. IDs are assigned automatically; marks must be from 0 to 100.
```sh
mkdir -p build && javac -d build 36-projects/StudentManagementSystem.java
java -cp build StudentManagementSystem
```
Records are kept only while the program runs.

### Library management system
[LibraryManagementSystem.java](36-projects/LibraryManagementSystem.java) keeps an in-memory list of books and lets you add, view, borrow, and return them by ID.
```sh
mkdir -p build && javac -d build 36-projects/LibraryManagementSystem.java
java -cp build LibraryManagementSystem
```
Book data lasts for the current run only.

### Bank management system
[BankManagementSystem.java](36-projects/BankManagementSystem.java) simulates one in-memory bank account with deposit, withdrawal, and balance options. It rejects nonpositive amounts and prevents overdrafts.
```sh
mkdir -p build && javac -d build 36-projects/BankManagementSystem.java
java -cp build BankManagementSystem
```

### Employee management system
[EmployeeManagementSystem.java](36-projects/EmployeeManagementSystem.java) keeps employee names and salaries in memory and provides add, list, search, and delete operations by automatically assigned ID.
```sh
mkdir -p build && javac -d build 36-projects/EmployeeManagementSystem.java
java -cp build EmployeeManagementSystem
```
Salary must be zero or greater; records last for the current run only.

### Hospital management system
[HospitalManagementSystem.java](36-projects/HospitalManagementSystem.java) stores patient names and conditions in memory and lets you register, list, and search records by ID.
```sh
mkdir -p build && javac -d build 36-projects/HospitalManagementSystem.java
java -cp build HospitalManagementSystem
```
Records last for the current run only; this example is for programming practice, not clinical use.

### Inventory management system
[InventoryManagementSystem.java](36-projects/InventoryManagementSystem.java) stores item names and quantities in memory and supports adding, listing, and finding items by ID.
```sh
mkdir -p build && javac -d build 36-projects/InventoryManagementSystem.java
java -cp build InventoryManagementSystem
```
Quantities must be zero or greater; data lasts for the current run only.

### Quiz application
[QuizApplication.java](36-projects/QuizApplication.java) asks three multiple-choice questions and reports the score.
```sh
mkdir -p build && javac -d build 36-projects/QuizApplication.java
java -cp build QuizApplication
```
Enter one answer number (1–3) for each question.

### ATM simulator
[AtmSimulator.java](36-projects/AtmSimulator.java) simulates balance checks, deposits, and withdrawals for an in-memory account starting with 1000.
```sh
mkdir -p build && javac -d build 36-projects/AtmSimulator.java
java -cp build AtmSimulator
```
Nonpositive transactions and withdrawals beyond the balance are rejected.

### Contact management system
[ContactManagementSystem.java](36-projects/ContactManagementSystem.java) stores contacts in memory and supports adding, listing, and case-insensitive name search.
```sh
mkdir -p build && javac -d build 36-projects/ContactManagementSystem.java
java -cp build ContactManagementSystem
```
Contacts last for the current run only.

### Tic-tac-toe
[TicTacToe.java](36-projects/TicTacToe.java) is a two-player console game with turn validation, win detection, and draw detection.
```sh
mkdir -p build && javac -d build 36-projects/TicTacToe.java
java -cp build TicTacToe
```
Players take turns choosing an empty square numbered 1 through 9.

## Java-specific programs

### Package creation
[PackageExample.java](31-java-specific/packages/PackageExample.java) demonstrates declaring and running a class in the `packages` package.
```sh
mkdir -p build
javac -d build 31-java-specific/packages/PackageExample.java
java -cp build packages.PackageExample
```
Enter a non-empty name at the prompt.

### Interface implementation
[InterfaceExample.java](31-java-specific/InterfaceExample.java) defines a `Shape` interface and implements it in `Circle` and `Rectangle` classes.
```sh
mkdir -p build && javac -d build 31-java-specific/InterfaceExample.java
java -cp build InterfaceExample
```
The program prints the area of one circle and one rectangle.
