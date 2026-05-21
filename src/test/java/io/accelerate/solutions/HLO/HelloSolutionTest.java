package io.accelerate.solutions.HLO;

import io.accelerate.solutions.SUM.SumSolution;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class HelloSolutionTest {
    private HelloSolution hello;

    @BeforeEach
    public void setUp() {
        hello = new HelloSolution();
    }

    @Test
    public void shouldSayHelloWithFriendNameWhenNameIsFilled() {
        assertThat(hello.hello("Lucas"), equalTo("Hello World, Lucas!"));
    }

    @Test
    public void shouldSayGenericHelloWhenNameIsNotFilled() {
        assertThat(hello.hello(""), equalTo("Hello World!"));
    }

    @Test
    public void shouldSayGenericHelloWhenNameIsFilledUsingEmptySpaces() {
        assertThat(hello.hello("  "), equalTo("Hello World!"));
    }
}

