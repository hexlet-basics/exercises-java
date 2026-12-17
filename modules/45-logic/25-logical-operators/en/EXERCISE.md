
Implement the method `isLeapYear()`, which determines whether a year is a leap year or not. A year is a leap year if it is a multiple of (that is, divides without a remainder by) 400, or if it is at the same time a multiple of 4 and not a multiple of 100. As you can see, all the necessary logic is already contained in the definition; all that is left is to put it into code:

```java
App.isLeapYear(2018); // false
App.isLeapYear(2017); // false
App.isLeapYear(2016); // true
```

There are several conditions because the Earth goes around the Sun in about 365 days, 5 hours and 49 minutes. Over four years the extra hours add up to almost a full day, so every fourth year gets an additional day. They fall about 45 minutes short of a full day, and over 400 years that gives three days too many. They are removed by the years that are divisible by 100 but not by 400. That is why 1900 was a common year and 2000 was a leap year.

Being a multiple can be checked like this:

```java
// % - returns the remainder of dividing the left operand by the right one
// We check that number is a multiple of 10
number % 10 == 0

// We check that number is not a multiple of 10
number % 10 != 0
```
