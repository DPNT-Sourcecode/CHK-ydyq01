package io.accelerate.solutions.CHK;

import io.accelerate.builders.SupermarketBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CheckoutSolution {

    private Supermarket supermarket;

    public CheckoutSolution() {
        this.supermarket = new SupermarketBuilder()
                .addProduct(new Product('A', 50, new Promotion(3, 130)))
                .addProduct(new Product('B', 30, new Promotion(2, 45)))
                .addProduct(new Product('C', 20))
                .addProduct(new Product('D', 15))
                .build();
    }

    public Integer checkout(String skus) {
        if (skus == null) { // should empty basket be illegal?
            return -1;
        }

        if (skus.isBlank()) {
            return 0;
        }

        HashMap<Character, Integer> basket = new HashMap<>();
        for (char sku : skus.toCharArray()) {
            basket.merge(sku, 1, Integer::sum);
        }

        int basketPrice = 0;
        for (Map.Entry<Character, Integer> productCount : basket.entrySet()) {
            char sku =  productCount.getKey();
            int count = productCount.getValue();

            Product product = this.supermarket.getProduct(sku);
            if (Objects.isNull(product))
                return -1;

            basketPrice += product.getBasketPrice(count);
        }

        return basketPrice;
    }
}





