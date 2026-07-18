# LeetCode Solutions - Day 04

This repository contains Java solutions to popular LeetCode problems with their problem descriptions, approaches, time complexity, space complexity, and examples.

## 📘 Problems Solved

| # | LeetCode | Problem | Topic | Approach | Time Complexity | Space Complexity |
|---|----------|---------|-------|----------|-----------------|------------------|
| 1 | 9 | Palindrome Number | Mathematics | Reverse Number | O(log n) | O(1) |
| 2 | 12 | Integer to Roman | Strings, Greedy | Greedy Value Mapping | O(1) | O(1) |
| 3 | 13 | Roman to Integer | Strings, Mathematics | Compare Current and Next Value | O(n) | O(1) |
| 4 | 509 | Fibonacci Number | Mathematics | Iterative Approach | O(n) | O(1) |
| 5 | 1979 | Find Greatest Common Divisor of Array | Arrays, Mathematics | Euclidean Algorithm | O(n + log(max)) | O(1) |

---

# 📌 Problem Descriptions

## 🔹 LeetCode 9 – Palindrome Number

Given an integer `x`, return `true` if `x` is a palindrome, otherwise return `false`.

### Approach

- Store the original number.
- Reverse the digits using modulo and division.
- Compare the reversed number with the original number.

### Example

**Input**

x = 121


**Output**

true


**Explanation**

Reverse of `121` is `121`, so it is a palindrome.

---

## 🔹 LeetCode 12 – Integer to Roman

Given an integer, convert it into a Roman numeral.

### Approach

- Store Roman values and symbols in descending order.
- Pick the largest possible value.
- Append its symbol and subtract the value.
- Repeat until the number becomes zero.

### Example

**Input**

num = 58


**Output**

LVIII


**Explanation**


50 + 5 + 1 + 1 + 1 = 58


---

## 🔹 LeetCode 13 – Roman to Integer

Given a Roman numeral, convert it into an integer.

### Approach

- Create a mapping for Roman symbols.
- Compare the current value with the next value.
- If current value is smaller, subtract it.
- Otherwise, add it to the result.

### Example

**Input**

s = "MCMIV"


**Output**

1904


**Explanation**


M = 1000
CM = 900
IV = 4

Total = 1904


---

## 🔹 LeetCode 509 – Fibonacci Number

Given `n`, return the nth Fibonacci number.

The Fibonacci sequence:


F(0) = 0
F(1) = 1
F(n) = F(n-1) + F(n-2)


### Approach

- Maintain two variables for previous Fibonacci numbers.
- Calculate the next value iteratively.
- Update variables after every step.
- Return the nth Fibonacci number.

### Example

**Input**

n = 4


**Output**

3


**Explanation**


F(4) = F(3) + F(2)
= 2 + 1
= 3


---

## 🔹 LeetCode 1979 – Find Greatest Common Divisor of Array

Given an integer array `nums`, find the GCD of the smallest and largest numbers in the array.

### Approach

- Find the minimum and maximum elements.
- Apply Euclidean Algorithm.
- Return the GCD value.

### Example

**Input**

nums = [2,5,6,9,10]


**Output**

2


**Explanation**


Minimum = 2
Maximum = 10

GCD(2,10) = 2


---

# 💻 Technologies Used

- Java
- VS Code
- LeetCode
- Git & GitHub
