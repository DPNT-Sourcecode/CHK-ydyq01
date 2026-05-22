package io.accelerate.builder;

import io.accelerate.solutions.CHK.domain.Product;
import io.accelerate.solutions.CHK.domain.PromotionGroup;
import io.accelerate.solutions.CHK.domain.Supermarket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SupermarketBuilder {
    private HashMap<Character, Product> products = new HashMap<>();

    private List<PromotionGroup> promotionGroups = new ArrayList<>();

    public SupermarketBuilder addProduct(Product product) {
        this.products.put(product.getSKU(), product);
        return this;
    }

    public SupermarketBuilder addPromotionGroup(PromotionGroup promotionGroup) {
        this.promotionGroups.add(promotionGroup);
        return this;
    }

    public Supermarket build() {
        return new Supermarket(this.products, this.promotionGroups);
    }
}

