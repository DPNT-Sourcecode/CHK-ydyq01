package io.accelerate.solutions.CHK;

import io.accelerate.runner.SolutionNotImplementedException;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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
            Promotion promotion = product.getPromotion();
            if (Objects.isNull(promotion)) {
                basketPrice += count * product.getPrice();
            } else {
                int applyDiscount = count / promotion.getRequiredItems();
                int extra = count % promotion.getRequiredItems();

                int promotionPrice = applyDiscount * promotion.getPrice();
                int extraProductsPrice = extra * product.getPrice();

                basketPrice += promotionPrice + extraProductsPrice;
            }
        }

        return basketPrice;
    }
}



