package io.accelerate.solutions.CHK.domain;

import java.util.HashMap;
import java.util.List;

public class Supermarket {

    private HashMap<Character, Product> products;

    private List<PromotionGroup> promotionGroups;

    public Supermarket(HashMap<Character, Product> products, List<PromotionGroup> promotionGroups) {
        this.products = products;
        this.promotionGroups = promotionGroups;
    }

    public Product getProduct(char SKU) {
        return this.products.get(SKU);
    }

    public List<PromotionGroup> getPromotionGroups() {
        return this.promotionGroups;
    }
}

