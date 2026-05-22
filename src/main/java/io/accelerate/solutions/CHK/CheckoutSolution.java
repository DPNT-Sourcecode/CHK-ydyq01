package io.accelerate.solutions.CHK;

import io.accelerate.builders.SupermarketBuilder;

import java.util.*;

public class CheckoutSolution {

    private Supermarket supermarket;

    public CheckoutSolution() {


        Product A = new Product('A', 50, List.of(new Promotion(3, 130), new Promotion(5, 200)));
        Product B = new Product('B', 30, List.of(new Promotion(2, 45)));
        Product C = new Product('C', 20);
        Product D = new Product('D', 15);
        Product E = new Product('E', 40, List.of(new Promotion(2, 80, B)));
        Product F = new Product('F', 10, List.of(new Promotion(3, 20, new Product('F', 10))));

        this.supermarket = new SupermarketBuilder()
                .addProduct(A)
                .addProduct(B)
                .addProduct(C)
                .addProduct(D)
                .addProduct(E)
                .addProduct(F)
                .build();
    }

    public Integer checkout(String skus) {
        if (skus == null) { // should empty basket be illegal?
            return -1;
        }

        if (skus.isBlank()) {
            return 0;
        }

        // Get total amount of each product
        HashMap<Character, Integer> basket = new HashMap<>();
        for (char sku : skus.toCharArray()) {
            basket.merge(sku, 1, Integer::sum);
        }

        // Remove free products rewards from promotions
        HashMap<Character, Integer> freeProducts = new HashMap<>();
        for (Map.Entry<Character, Integer> productCount : basket.entrySet()) {
            char sku =  productCount.getKey();
            int count = productCount.getValue();

            Product product = this.supermarket.getProduct(sku);
            if (Objects.isNull(product))
                return -1;

            HashMap<Character, Integer> actualFreeProducts = product.getFreeProductsReward(count);

            actualFreeProducts.forEach((actualSku, actualCount) -> freeProducts.merge(actualSku, actualCount, Integer::sum));
        }

        for (Map.Entry<Character, Integer> productCount : freeProducts.entrySet()) {
            char sku = productCount.getKey();
            int freeProductCount = productCount.getValue();
            int basketProductCount = basket.getOrDefault(sku, 0);

            int newCount = Math.max(0, basketProductCount - freeProductCount);
            if (newCount > 0) {
                basket.put(sku, newCount);
            } else {
                basket.remove(sku);
            }
        }

        // Get basket price by adding prices of each product in basket
        int basketPrice = 0;
        for (Map.Entry<Character, Integer> productCount : basket.entrySet()) {
            char sku = productCount.getKey();
            int count = productCount.getValue();

            Product product = this.supermarket.getProduct(sku);
            if (Objects.isNull(product))
                return -1;

            basketPrice += product.getBasketPrice(count);
        }

        return basketPrice;
    }
}



