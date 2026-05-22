package io.accelerate.solutions.CHK.domain;

import java.util.HashMap;
import java.util.LinkedHashSet;

public class PromotionGroup {
    private LinkedHashSet<Character> productKeys;

    private int requiredItems;

    private int price;

    public PromotionGroup(LinkedHashSet<Character> productKeys, int requiredItems, int price) {
        this.productKeys = productKeys;
        this.requiredItems = requiredItems;
        this.price = price;
    }

    public PromotionGroupApplyResult apply(HashMap<Character, Integer> basket) {
        int productsFromGroupInBasket = 0;
        for (char sku : productKeys) {
            productsFromGroupInBasket += basket.getOrDefault(sku, 0);
        }

        int timesPromoWasApplied = productsFromGroupInBasket / this.requiredItems;
        if (timesPromoWasApplied == 0) {
            return new PromotionGroupApplyResult(basket, 0);
        }

        HashMap<Character, Integer> billableBasket = new HashMap<>(basket);

        int amountOfProductsToRemove = timesPromoWasApplied * this.requiredItems;
        for (char sku : productKeys) {
            if (amountOfProductsToRemove <= 0) {
                break;
            }

            int productsInBasket = billableBasket.getOrDefault(sku, 0);
            if (productsInBasket > amountOfProductsToRemove) {
                billableBasket.put(sku, productsInBasket - amountOfProductsToRemove);
                amountOfProductsToRemove = 0;
            } else {
                billableBasket.remove(sku);
                amountOfProductsToRemove = amountOfProductsToRemove - productsInBasket;
            }
        }

        return new PromotionGroupApplyResult(billableBasket, timesPromoWasApplied * this.price);
    }
}

