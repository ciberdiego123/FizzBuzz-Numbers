package com.company;

import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.Assert.assertEquals;

public class FizzBuzzSequenceTest {

    FizzBuzzSequence fizzBuzzSequence = new FizzBuzzSequence(new FizzBuzzConverter());

    @Test
    public void oneToFiveTest() {
        assertEquals("12Fizz4Buzz", fizzBuzzSequence.generate(1, 5));
    }

    @Test
    public void oneToTenTest() {
        assertEquals("12Fizz4BuzzFizz78FizzBuzz", fizzBuzzSequence.generate(1, 10));
    }

    @Test
    public void oneToOneHundredTest() throws IOException {
        // The file has one value per line; the generated text has no separators
        String expected = Files.readString(Paths.get("resources/FizzBuzz100.txt")).replaceAll("\\s", "");
        assertEquals(expected, fizzBuzzSequence.generate(1, 100));
    }
}
