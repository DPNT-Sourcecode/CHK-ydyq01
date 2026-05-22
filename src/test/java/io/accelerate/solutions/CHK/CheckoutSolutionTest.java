package io.accelerate.solutions.CHK;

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

    // Round 1

    @Test
    @DisplayName("Should return 0 when basket is empty")
    public void shouldInvalidateCheckoutWhenBasketIsEmpty() {
        assertThat(solution.checkout(""), equalTo(0));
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
        assertThat(solution.checkout("AAA"), equalTo(130));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 5 units of product A")
    public void shouldCompleteCheckoutWhenBasketContains5unitsOfProductA() {
        assertThat(solution.checkout("AAAAA"), equalTo(200));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 8 units of product A, applying two different promotions for A")
    public void shouldCompleteCheckoutWhenBasketContains8unitsOfProductA() {
        assertThat(solution.checkout("AAAAAAAA"), equalTo(330));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 5 units of product A, applying two different promotions for A and resting 1 normal price")
    public void shouldCompleteCheckoutWhenBasketContains9unitsOfProductA() {
        assertThat(solution.checkout("AAAAAAAAA"), equalTo(380));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 2 units of product B")
    public void shouldCompleteCheckoutWhenBasketContains3unitsOfProductB() {
        assertThat(solution.checkout("BB"), equalTo(45));
    }

    @Test
    @DisplayName("Should invalidate checkout when basket contains an invalid SKU")
    public void shouldInvalidateCheckoutWhenBasketContainsAnInvalidSKU() {
        assertThat(solution.checkout("ABCa"), equalTo(-1));
    }

    // Round 2

    @Test
    @DisplayName("Should complete checkout when basket contains 2 units of product E, getting 1 free B")
    public void shouldCompleteCheckoutWhenBasketContains2unitsOfProductAndGet1FreeB() {
        assertThat(solution.checkout("EEB"), equalTo(80));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 4 units of product E, getting 2 free B")
    public void shouldCompleteCheckoutWhenBasketContains4unitsOfProductAndGet2FreeB() {
        assertThat(solution.checkout("EEEEBB"), equalTo(160));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 4 units of product E, getting 2 free B, but order doesn't matter")
    public void shouldCompleteCheckoutWhenBasketContains4unitsOfProductAndGet2FreeBButOrderDoesntMatter() {
        assertThat(solution.checkout("BEBEEE"), equalTo(160));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 2 units of product E, but client don't want a free B")
    public void shouldCompleteCheckoutWhenBasketContains4unitsOfProductButClientDontWantAFreeB() {
        assertThat(solution.checkout("EE"), equalTo(80));
    }

    // Round 3

    @Test
    @DisplayName("Should complete checkout when basket contains 3 units of product F but 1 F is free")
    public void shouldCompleteCheckoutWhenBasketContains3unitsOfProductAnd1OfThemIsFree() {
        assertThat(solution.checkout("FFF"), equalTo(20));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 6 units of product F but 2 F are free")
    public void shouldCompleteCheckoutWhenBasketContains4unitsOfProductAnd2OfThemAreFree() {
        assertThat(solution.checkout("FFFFFF"), equalTo(40));
    }

    @Test
    @DisplayName("Should complete checkout when basket contains 2 units of product F, but client don't want an extra free F")
    public void shouldCompleteCheckoutWhenBasketContains2unitsOfProductButClientDontWantAFreeF() {
        assertThat(solution.checkout("FF"), equalTo(20));
    }

    // Round 4
    // Looks like on round 4, we only added more products, no new rules.
    // Because of that, I'll add only one extra test to verify a checkout containing
    // some of the new products in the basket.

    @Test
    @DisplayName("Should complete checkout when basket contains multiple products and promotions")
    public void shouldCompleteCheckoutWhenBasketContainsMultipleProductsAndPromotions() {
        // Basket: 3Ks / 2Vs / 8Ss / 2Y / 4Us / 3N (no extra M in basket)
        // Prices: 190 /  90 / 135 + 20 / 120 / 120 = 820 (Total)
        assertThat(solution.checkout("KKVVKSSSSYSSSSUUUUYNNN"), equalTo(675));
    }

    // Round 5 just updated test above

}


