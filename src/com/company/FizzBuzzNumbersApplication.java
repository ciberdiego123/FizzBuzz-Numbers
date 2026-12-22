package com.company;

public class FizzBuzzNumbersApplication {

    public static void main(String[] args) {
        FizzBuzzSequence sequence = new FizzBuzzSequence(new FizzBuzzConverter());
        System.out.println(sequence.generate(1, 100));
    }
}
