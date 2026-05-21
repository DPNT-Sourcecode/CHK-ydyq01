package io.accelerate.solutions.CHK;

import io.accelerate.solutions.HLO.HelloSolution;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CheckoutSolutionTest {
    private CheckoutSolution solution;

    @BeforeEach
    public void setUp() {
        solution = new CheckoutSolution();
    }

    @Test
    @DisplayName(""")
    public void checkoutWhenOnlyOneAProductIsInTheBasket() {
        assertThat(solution.checkout("A"), equalTo(""));
    }
}

