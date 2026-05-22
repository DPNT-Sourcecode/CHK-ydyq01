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
        HashMap<Character, Integer> basket
        return new PromotionGroupApplyResult(basket, 0);
    }
}



