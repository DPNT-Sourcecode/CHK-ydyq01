package io.accelerate.solutions.CHK;

import io.accelerate.runner.SolutionNotImplementedException;

import java.util.HashMap;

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

        HashMap<Character, Integer> basket = new HashMap<Character, Integer>();
        for (char sku : skus.toCharArray()) {
            basket.merge(sku, 1, Integer::sum);
        }

        for (char product : basket.entrySet()) {

        }

        return basketPrice;
    }
}




