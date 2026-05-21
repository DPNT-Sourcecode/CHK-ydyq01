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
        Product A = new Product('A', 50, new Promotion(3, 130));
        Product B = new Product('B', 30, new Promotion(2, 45));
        Product C = new Product('C', 20);
        Product D = new Product('D', 15);

        Supermarket supermarket = new Supermarket();

        supermarket.addProduct(A);
        supermarket.addProduct(B);
        supermarket.addProduct(C);
        supermarket.addProduct(D);

        solution = new CheckoutSolution(supermarket);
    }

    @Test
    @DisplayName("Should complete checkout when basket contains only product A")
    public void shouldCompleteCheckoutWhenBasketContainsOnlyProductA() {
        assertThat(solution.checkout("A"), equalTo(50));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains only product B")
    public void shouldCompleteCheckoutWhenBasketContainsOnlyProductB() {
        assertThat(solution.checkout("B"), equalTo(30));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains only product C")
    public void shouldCompleteCheckoutWhenBasketContainsOnlyProductC() {
        assertThat(solution.checkout("C"), equalTo(20));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains only product C")
    public void shouldCompleteCheckoutWhenBasketContainsOnlyProductD() {
        assertThat(solution.checkout("D"), equalTo(15));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 3 units of product A")
    public void shouldCompleteCheckoutWhenBasketContains3unitsOfProductA() {
        assertThat(solution.checkout("3A"), equalTo(130));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 3 units of product B")
    public void shouldCompleteCheckoutWhenBasketContains3unitsOfProductB() {
        assertThat(solution.checkout("2B"), equalTo(45));
    }
}
