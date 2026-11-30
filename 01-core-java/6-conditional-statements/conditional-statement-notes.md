# Java Conditional Statements

## 📌 Overview

Decision-making statements control the program flow based on conditions. They allow the program to execute different code blocks based on whether conditions are true or false.

---

## 1️⃣ IF Statement

**Definition:**
The `if` statement is the simplest decision-making statement. It executes a block of code only if a specific condition is true.

**Syntax:**
```java
if (condition) {
    // Statements executed if condition is true
}
```

**How It Works:**
- Control reaches the `if` statement
- Condition is evaluated (must be boolean)
- If **TRUE** → body executes
- If **FALSE** → body is skipped
- Flow continues after `if` block

**Example — With Curly Braces:**
```java
int i = 10;
if (i < 15) {
    System.out.println("10 is less than 15");
}
// Output:
// 10 is less than 15
```

**✅ Key Points:**
- Condition must return boolean (`true`/`false`)
- Use `{}` for multiple statements
- Single statement can skip `{}` (not recommended)
- Only executes when condition is **TRUE**

---

## 2️⃣ IF-ELSE Statement

**Definition:**
The `if-else` statement executes one block if condition is **TRUE** and another block if condition is **FALSE**.

**Syntax:**
```java
if (condition) {
    // Executes if condition is true
} else {
    // Executes if condition is false
}
```

**How It Works:**
- Control reaches `if` statement
- Condition is evaluated
- If **TRUE** → `if` block executes, `else` block skips
- If **FALSE** → `if` block skips, `else` block executes
- Flow continues after `if-else`

**Example 1 — Basic if-else:**
```java
int n = 10;

if (n > 5) {
    System.out.println("The number is greater than 5");
} else {
    System.out.println("The number is 5 or less");
}
// Output: The number is greater than 5
```

**Dry Run:**
1. Program starts
2. `n = 10`
3. Check: `10 > 5` → TRUE
4. Execute `if` block → print `"The number is greater than 5"`
5. Skip `else` block
6. Program ends

**Example 2 — Even or Odd:**
```java
int num = 7;

if (num % 2 == 0) {
    System.out.println(num + " is Even");
} else {
    System.out.println(num + " is Odd");
}
// Output: 7 is Odd
```

**Example 3 — Pass or Fail:**
```java
int marks = 45;

if (marks >= 50) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
// Output: Fail
```

**Example 4 — With User Input:**
```java
Scanner sc = new Scanner(System.in);
System.out.print("Enter your age: ");
int age = sc.nextInt();

if (age >= 18) {
    System.out.println("You can vote");
} else {
    System.out.println("You cannot vote yet");
}
```

---

## 3️⃣ NESTED IF-ELSE Statement

**Definition:**
Nested `if` means placing an `if` statement inside another `if` statement.

**Syntax:**
```java
if (condition1) {
    // Code block 1
    if (condition2) {
        // Code block 2 (nested)
    }
}
```

**Example 1 — Blood Donation Eligibility:**
```java
int age = 25;
double weight = 65.5;

if (age >= 18) {
    if (weight >= 50.0) {
        System.out.println("You are eligible to donate blood");
    } else {
        System.out.println("You must weigh at least 50 kg");
    }
} else {
    System.out.println("You must be at least 18 years old");
}
// Output: You are eligible to donate blood
```

**Explanation:**
- First check: `age >= 18` → TRUE
- Second check: `weight >= 50.0` → TRUE
- Execute innermost block

**Example 2 — Grade System:**
```java
int marks = 85;

if (marks >= 50) {
    if (marks >= 90) {
        System.out.println("Grade: A");
    } else if (marks >= 80) {
        System.out.println("Grade: B");
    } else {
        System.out.println("Grade: C");
    }
} else {
    System.out.println("Fail");
}
// Output: Grade: B
```

**Example 3 — Login Validation:**
```java
String username = "admin";
String password = "pass123";

if (username.equals("admin")) {
    if (password.equals("pass123")) {
        System.out.println("Login Successful");
    } else {
        System.out.println("Incorrect Password");
    }
} else {
    System.out.println("User not found");
}
// Output: Login Successful
```

**⚠️ Important Note:**
- An `else` must have a corresponding `if`
- Cannot write `else` without `if`
- Proper indentation improves readability

---

## 4️⃣ IF-ELSE-IF Ladder

**Definition:**
Multiple conditions are checked sequentially. First **TRUE** condition executes, rest are skipped.

**Syntax:**
```java
if (condition1) {
    // Code for condition1
} else if (condition2) {
    // Code for condition2
} else if (condition3) {
    // Code for condition3
} else {
    // Default code if all false
}
```

**Example 1 — Grade Calculation:**
```java
int marks = 75;

if (marks >= 90) {
    System.out.println("Grade: A+");
} else if (marks >= 80) {
    System.out.println("Grade: A");
} else if (marks >= 70) {
    System.out.println("Grade: B");
} else if (marks >= 60) {
    System.out.println("Grade: C");
} else if (marks >= 50) {
    System.out.println("Grade: D");
} else {
    System.out.println("Grade: F (Fail)");
}
// Output: Grade: B
```

**Example 2 — Day of Week:**
```java
int day = 3;

if (day == 1) {
    System.out.println("Monday");
} else if (day == 2) {
    System.out.println("Tuesday");
} else if (day == 3) {
    System.out.println("Wednesday");
} else if (day == 4) {
    System.out.println("Thursday");
} else if (day == 5) {
    System.out.println("Friday");
} else if (day == 6) {
    System.out.println("Saturday");
} else if (day == 7) {
    System.out.println("Sunday");
} else {
    System.out.println("Invalid day");
}
// Output: Wednesday
```

**Example 3 — Temperature Check:**
```java
int temp = 25;

if (temp > 35) {
    System.out.println("Very Hot");
} else if (temp > 25) {
    System.out.println("Hot");
} else if (temp > 15) {
    System.out.println("Pleasant");
} else if (temp > 5) {
    System.out.println("Cold");
} else {
    System.out.println("Very Cold");
}
// Output: Pleasant
```

---

## 5️⃣ SWITCH Statement

**Definition:**
The `switch` statement tests a variable against multiple values (cases). It's cleaner than long `if-else-if` ladders.

**Syntax:**
```java
switch (expression) {
    case value1:
        // Code for value1
        break;
    case value2:
        // Code for value2
        break;
    case value3:
        // Code for value3
        break;
    default:
        // Default code
}
```

**How It Works:**
- Expression is evaluated once
- Value is compared with each case
- If match found → execute that case
- `break` exits switch
- If no match → `default` executes (optional)

**Example 1 — Day of Week:**
```java
int day = 3;

switch (day) {
    case 1: System.out.println("Monday");    break;
    case 2: System.out.println("Tuesday");   break;
    case 3: System.out.println("Wednesday"); break;
    case 4: System.out.println("Thursday");  break;
    case 5: System.out.println("Friday");    break;
    case 6: System.out.println("Saturday");  break;
    case 7: System.out.println("Sunday");    break;
    default: System.out.println("Invalid day"); break;
}
// Output: Wednesday
```

**Example 2 — Calculator:**
```java
char operator = '+';
int a = 10, b = 5;
int result;

switch (operator) {
    case '+': result = a + b; System.out.println("Result: " + result); break;
    case '-': result = a - b; System.out.println("Result: " + result); break;
    case '*': result = a * b; System.out.println("Result: " + result); break;
    case '/': result = a / b; System.out.println("Result: " + result); break;
    default:  System.out.println("Invalid operator"); break;
}
// Output: Result: 15
```

**Example 3 — Grade Evaluation:**
```java
char grade = 'B';

switch (grade) {
    case 'A': System.out.println("Excellent!"); break;
    case 'B': System.out.println("Good!");      break;
    case 'C': System.out.println("Average");    break;
    case 'D': System.out.println("Poor");       break;
    case 'F': System.out.println("Failed");     break;
    default:  System.out.println("Invalid grade"); break;
}
// Output: Good!
```

**Example 4 — Month Days:**
```java
int month = 2;
int year = 2024;
int days;

switch (month) {
    case 1: case 3: case 5: case 7: case 8: case 10: case 12:
        days = 31; break;
    case 4: case 6: case 9: case 11:
        days = 30; break;
    case 2:
        if (year % 4 == 0) {
            days = 29; // Leap year
        } else {
            days = 28;
        }
        break;
    default:
        days = 0;
        System.out.println("Invalid month");
        break;
}
System.out.println("Days: " + days);
// Output: Days: 29
```

**Example 5 — Without Break (Fall-Through):**
```java
int num = 2;

switch (num) {
    case 1: System.out.println("One");
    case 2: System.out.println("Two");
    case 3: System.out.println("Three");
    default: System.out.println("Default");
}
// Output:
// Two
// Three
// Default
```
> **Explanation:** Without `break`, execution continues to next cases (fall-through).

**Switch with Strings (Java 7+):**
```java
String fruit = "Apple";

switch (fruit) {
    case "Apple":  System.out.println("Red fruit");     break;
    case "Banana": System.out.println("Yellow fruit");  break;
    case "Orange": System.out.println("Orange fruit");  break;
    default:       System.out.println("Unknown fruit"); break;
}
// Output: Red fruit
```

**Enhanced Switch (Java 14+):**
```java
int day = 3;

String dayType = switch (day) {
    case 1, 2, 3, 4, 5 -> "Weekday";
    case 6, 7          -> "Weekend";
    default            -> "Invalid";
};

System.out.println(dayType);
// Output: Weekday
```

**⚠️ Important Points About Switch:**

| Point | Detail |
|-------|--------|
| `break` | Essential — prevents fall-through |
| `default` | Optional — executes if no match |
| Works with | `byte`, `short`, `int`, `char`, `String`, `enum` |
| Does NOT work with | `float`, `double`, `long`, `boolean` |
| Case values | Must be constants (not variables) |
| Multiple cases | Can share the same code block |

---

## 6️⃣ TERNARY OPERATOR (Conditional Operator)

**Definition:**
The ternary operator is a compact shorthand for simple `if-else` statements. It's called ternary because it takes **three operands**.

**Syntax:**
```java
variable = (condition) ? value_if_true : value_if_false;
```

**Equivalent If-Else:**
```java
// Ternary
int result = (a > b) ? a : b;

// Equivalent if-else
int result;
if (a > b) {
    result = a;
} else {
    result = b;
}
```

**Example 1 — Find Maximum:**
```java
int a = 20, b = 10;
int max = (a > b) ? a : b;
System.out.println("Maximum: " + max);
// Output: Maximum: 20
```

**Example 2 — Even or Odd:**
```java
int num = 7;
String result = (num % 2 == 0) ? "Even" : "Odd";
System.out.println(num + " is " + result);
// Output: 7 is Odd
```

**Example 3 — Pass or Fail:**
```java
int marks = 55;
String status = (marks >= 50) ? "Pass" : "Fail";
System.out.println("Status: " + status);
// Output: Status: Pass
```

**Example 4 — Absolute Value:**
```java
int num = -5;
int absolute = (num < 0) ? -num : num;
System.out.println("Absolute value: " + absolute);
// Output: Absolute value: 5
```

**Example 5 — Nested Ternary:**
```java
int a = 20, b = 10, c = 30;
int max = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
System.out.println("Maximum: " + max);
// Output: Maximum: 30
```

**Breakdown:**
- Step 1: `a > b?` → `20 > 10` → TRUE
- Step 2: `a > c?` → `20 > 30` → FALSE
- Step 3: Return `c` → `30`

**Example 6 — Grade System (Nested):**
```java
int marks = 85;
String grade = (marks >= 90) ? "A+" :
               (marks >= 80) ? "A"  :
               (marks >= 70) ? "B"  :
               (marks >= 60) ? "C"  : "F";
System.out.println("Grade: " + grade);
// Output: Grade: A
```

**Example 7 — Discount Calculation:**
```java
double price = 1000;
boolean isMember = true;
double discount = isMember ? (price * 0.10) : 0;
double finalPrice = price - discount;

System.out.println("Final Price: " + finalPrice);
// Output: Final Price: 900.0
```

**✅ Advantages:**
- **Concise** — One-liner for simple conditions
- **Readable** — For simple logic
- **Efficient** — Fast execution
- **Flexible** — Can be used in expressions

**⚠️ Limitations:**
- Not for complex logic
- Hard to debug when nested deeply
- Reduces readability if overused
- Cannot handle multiple statements

---

## 📊 Comparison Table

| Feature | `if` | `if-else` | `if-else-if` | `switch` | Ternary |
|---------|------|-----------|--------------|----------|---------|
| Conditions | 1 | 2 | Multiple | Multiple | 1 |
| Branches | 1 | 2 | Many | Many | 2 |
| Syntax | Simple | Simple | Medium | Clean | Very Short |
| Use Case | Single check | Two options | Multiple checks | Equality checks | Simple assignments |
| Data Types | Any boolean | Any boolean | Any boolean | Limited types | Any boolean |
| Readability | High | High | Medium | High | Medium |
| Best For | Optional code | Binary choice | Priority checks | Menu selection | Quick conditions |

---

## 🔥 Decision-Making Best Practices

### When to Use Each

**Use `IF` when:**
Single condition to check; code executes only when TRUE.
```java
if (age >= 18) {
    System.out.println("Eligible to vote");
}
```

**Use `IF-ELSE` when:**
Two mutually exclusive options; must execute one of two blocks.
```java
if (num % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

**Use `IF-ELSE-IF` when:**
Multiple conditions with priority; conditions are ranges or complex.
```java
if (marks >= 90) {
    grade = "A";
} else if (marks >= 80) {
    grade = "B";
} else {
    grade = "C";
}
```

**Use `SWITCH` when:**
Testing single variable against multiple constants; menu-driven programs.
```java
switch (choice) {
    case 1: addRecord();    break;
    case 2: deleteRecord(); break;
    case 3: updateRecord(); break;
}
```

**Use `TERNARY` when:**
Simple conditional assignment; single-line conditions; returning values based on condition.
```java
int max = (a > b) ? a : b;
String status = (score >= 50) ? "Pass" : "Fail";
```

---

### Common Mistakes to Avoid

**❌ Mistake 1 — Missing Braces:**
```java
// WRONG - only first statement in if
if (x > 0)
    System.out.println("Positive");
    System.out.println("This always executes");  // NOT inside if!

// CORRECT
if (x > 0) {
    System.out.println("Positive");
    System.out.println("This is inside if");
}
```

**❌ Mistake 2 — Forgetting Break in Switch:**
```java
// WRONG - fall-through
switch (day) {
    case 1: System.out.println("Monday");
    case 2: System.out.println("Tuesday");
}

// CORRECT
switch (day) {
    case 1: System.out.println("Monday");  break;
    case 2: System.out.println("Tuesday"); break;
}
```

**❌ Mistake 3 — Using `=` Instead of `==`:**
```java
// WRONG - assignment (compilation error)
if (x = 5) { }

// CORRECT - comparison
if (x == 5) { }
```

**❌ Mistake 4 — Complex Nested Ternary:**
```java
// HARD TO READ
String result = (a > b) ? (c > d ? "case1" : "case2") : (e > f ? "case3" : "case4");

// BETTER - use if-else-if
if (a > b && c > d) {
    result = "case1";
} else if (a > b) {
    result = "case2";
}
// ...
```

---

## 📝 Cheat Sheet

| Concept | Syntax | Key Point |
|---------|--------|-----------|
| `if` | `if (cond) { }` | Executes only when TRUE |
| `if-else` | `if (cond) { } else { }` | One of two blocks always runs |
| Nested `if` | `if inside if` | Check multiple dependent conditions |
| `if-else-if` | `if / else if / else` | First TRUE condition wins |
| `switch` | `switch(var) { case x: break; }` | Equality checks only |
| Fall-through | No `break` in switch | Runs all cases after match |
| Enhanced switch | `case x -> value;` | Java 14+, no break needed |
| Ternary | `(cond) ? val1 : val2` | One-liner if-else |
| Nested ternary | `(cond) ? (cond2 ? a : b) : c` | Avoid if too complex |
| `=` vs `==` | Assignment vs Comparison | Never use `=` in conditions |