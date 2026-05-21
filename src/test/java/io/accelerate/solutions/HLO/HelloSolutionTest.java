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
    public void shouldSayHelloFriendNameWhenFriendNameIsFilled() {
        assertThat(hello.hello("Lucas"), equalTo("Hello, Lucas!"));
    }

    @Test
    public void shouldSayGenericHelloWhenFriendNameIsNull() {
        assertThat(hello.hello(null), equalTo("Hello, World!"));
    }

    @Test
    public void shouldSayGenericHelloWhenFriendNameIsNotFilled() {
        assertThat(hello.hello(""), equalTo("Hello, World!"));
    }

    @Test
    public void shouldSayGenericHelloWhenFriendNameIsFilledUsingEmptySpaces() {
        assertThat(hello.hello("  "), equalTo("Hello, World!"));
    }
}


