package com.company;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** Builds the FizzBuzz text for a range of numbers. */
public class FizzBuzzSequence {

    private final FizzBuzzConverter converter;

    public FizzBuzzSequence(FizzBuzzConverter converter) {
        this.converter = converter;
    }

    /** Both start and end are inclusive. */
    public String generate(int start, int end) {
        return IntStream.rangeClosed(start, end)
                .mapToObj(converter::convert)
                .collect(Collectors.joining());
    }
}
