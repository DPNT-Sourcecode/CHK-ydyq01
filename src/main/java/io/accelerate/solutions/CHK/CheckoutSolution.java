package io.accelerate.solutions.CHK;

import java.util.HashMap;
import java.util.Map;

public class CheckoutSolution {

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







