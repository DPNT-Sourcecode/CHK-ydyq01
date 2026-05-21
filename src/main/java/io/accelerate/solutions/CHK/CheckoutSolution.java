package io.accelerate.solutions.CHK;

import io.accelerate.runner.SolutionNotImplementedException;

public class CheckoutSolution {

    private Supermarket supermarket;

    public CheckoutSolution() {}

    public CheckoutSolution(Supermarket supermarket) {
        this.supermarket = supermarket;
    }

    public Integer checkout(String skus) {
        if (skus == null || skus.isBlank()) { // should empty basket be illegal?
            return -1;
        }

        Integer basketPrice = 0;
        skus.fo

        return basketPrice;
    }
}

