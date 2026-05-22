package io.accelerate.solutions.CHK.domain;

import java.util.HashMap;
import java.util.HashSet;

public class PromotionGroup {
    private HashSet<Character> productKeys;

    private int requiredItems;

    public PromotionGroup(HashSet<Character> productKeys, int requiredItems) {
        this.productKeys = productKeys;
        this.requiredItems = requiredItems;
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

        
    }
}





