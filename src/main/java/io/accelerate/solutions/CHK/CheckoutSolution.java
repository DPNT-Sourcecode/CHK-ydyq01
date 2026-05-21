package io.accelerate.solutions.CHK;

import io.accelerate.runner.SolutionNotImplementedException;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CheckoutSolution {

    private Supermarket supermarket;

    public CheckoutSolution() {
        Product A = new Product('A', 50, new Promotion(3, 130));
        Product B = new Product('B', 30, new Promotion(2, 45));
        Product C = new Product('C', 20);
        Product D = new Product('D', 15);

        this.supermarket = new Supermarket();

        supermarket.addProduct(A);
        supermarket.addProduct(B);
        supermarket.addProduct(C);
        supermarket.addProduct(D);
    }

    public Integer checkout(String skus) {
        if (skus == null || skus.isBlank()) { // should empty basket be illegal?
            return -1;
        }

        HashMap<Character, Integer> basket = new HashMap<Character, Integer>();
        for (String sku : skus.split(",")) {
            if (sku.length() == 1) {
                basket.merge(sku.charAt(0), 1, Integer::sum);
            } else {
                int count = Character.getNumericValue(sku.charAt(0));
                basket.merge(sku.charAt(1), count, Integer::sum);
            }
        }

        int basketPrice = 0;
        for (Map.Entry<Character, Integer> productCount : basket.entrySet()) {
            char sku =  productCount.getKey();
            int count = productCount.getValue();

            Product product = this.supermarket.getProduct(sku);
            basketPrice += product.getBasketPrice(count);
        }

        return basketPrice;
    }
}





