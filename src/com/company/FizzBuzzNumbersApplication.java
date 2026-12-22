package com.company;

public class FizzBuzzNumbersApplication {

    void main() {
        FizzBuzzSequence sequence = new FizzBuzzSequence(new FizzBuzzConverter());
        IO.println(sequence.generate(1, 100));
    }
}
