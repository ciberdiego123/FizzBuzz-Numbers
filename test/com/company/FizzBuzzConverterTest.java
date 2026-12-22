package com.company;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FizzBuzzConverterTest {

    FizzBuzzConverter fizzBuzzConverter = new FizzBuzzConverter();

    @Test
    public void convertOneTest() {
        String expected = "1";
        String actual = fizzBuzzConverter.convert(1);
        assertEquals(expected, actual);
    }

    @Test
    public void convertTwoTest() {
        String expected = "2";
        String actual = fizzBuzzConverter.convert(2);
        assertEquals(expected, actual);
    }


    @Test
    public void convertThreeTest() {
        String expected = "Fizz";
        String actual = fizzBuzzConverter.convert(3);
        assertEquals(expected, actual);
    }

    @Test
    public void convertFiveTest() {
        String expected = "Buzz";
        String actual = fizzBuzzConverter.convert(5);
        assertEquals(expected, actual);
    }

    @Test
    public void convertFifteenTest() {
        String expected = "FizzBuzz";
        String actual = fizzBuzzConverter.convert(15);
        assertEquals(expected, actual);
    }

    @Test
    public void convertThirtyTest() {
        String expected = "FizzBuzz";
        String actual = fizzBuzzConverter.convert(30);
        assertEquals(expected, actual);
    }

    @Test
    public void convertThirteenTest() {
        String expected = "Fizz";
        String actual = fizzBuzzConverter.convert(13);
        assertEquals(expected, actual);
    }

    @Test
    public void convertThirtyFiveTest() {
        String expected = "FizzBuzz";
        String actual = fizzBuzzConverter.convert(35);
        assertEquals(expected, actual);
    }

    @Test
    public void convertFiftyTest() {
        String expected = "Buzz";
        String actual = fizzBuzzConverter.convert(50);
        assertEquals(expected, actual);
    }

    @Test
    public void convertFiftyOneTest() {
        String expected = "FizzBuzz";
        String actual = fizzBuzzConverter.convert(51);
        assertEquals(expected, actual);
    }

    @Test
    public void convertFiftyTwoTest() {
        String expected = "Buzz";
        String actual = fizzBuzzConverter.convert(52);
        assertEquals(expected, actual);
    }

}
