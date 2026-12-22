# FizzBuzz Numbers

![Java 25](https://img.shields.io/badge/Java-25-orange)
![Maven](https://img.shields.io/badge/build-Maven-blue)
![JUnit 4](https://img.shields.io/badge/tests-JUnit%204-green)

A small Java application that prints the FizzBuzz numbers from 1 to 100, with a twist: a number also counts if it **contains** the digit, not only if it is a multiple.

## Rules

| Condition | Output | Examples |
|---|---|---|
| Multiple of 3, or contains a 3 | `Fizz` | 9, 31 |
| Multiple of 5, or contains a 5 | `Buzz` | 10, 52 |
| Both | `FizzBuzz` | 15, 51 |
| Neither | the number itself | 7, 22 |

The results are printed on one line with no separators. For 1 to 15:

```text
12Fizz4BuzzFizz78FizzBuzz11FizzFizz14FizzBuzz
```

## Getting started

You need **JDK 25**, with `JAVA_HOME` pointing to it. The included wrapper downloads Maven on first use.

```shell
./mvnw compile                                                  # build
java -cp target/classes com.company.FizzBuzzNumbersApplication  # run
./mvnw test                                                     # test
```

## Structure

| Class | Responsibility |
|---|---|
| [`FizzBuzzConverter`](src/com/company/FizzBuzzConverter.java) | Applies the rules to one number |
| [`FizzBuzzSequence`](src/com/company/FizzBuzzSequence.java) | Builds the text for a range of numbers |
| [`FizzBuzzNumbersApplication`](src/com/company/FizzBuzzNumbersApplication.java) | Entry point: prints 1 to 100 |

The tests are in [`test`](test), and the expected values for 1 to 100 are in [`resources/FizzBuzz100.txt`](resources/FizzBuzz100.txt).
