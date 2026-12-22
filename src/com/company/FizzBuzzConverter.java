package com.company;

/** Applies the FizzBuzz rule to a single number. */
public class FizzBuzzConverter {

    public String convert(int number) {
        boolean isFizz = isMultipleOfOrContains(number, 3);
        boolean isBuzz = isMultipleOfOrContains(number, 5);
        if (isFizz && isBuzz)
            return "FizzBuzz";
        if (isFizz)
            return "Fizz";
        if (isBuzz)
            return "Buzz";
        return String.valueOf(number);
    }

    private static boolean isMultipleOfOrContains(int number, int digit) {
        return number % digit == 0
                || String.valueOf(number).contains(String.valueOf(digit));
    }
}
