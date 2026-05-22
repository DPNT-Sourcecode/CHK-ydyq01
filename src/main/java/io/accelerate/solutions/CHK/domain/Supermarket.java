package io.accelerate.solutions.CHK.domain;

import java.util.HashMap;

public class Supermarket {

    private HashMap<Character, Product> products;

    public Supermarket(HashMap<Character, Product> products) {
        this.products = products;
    }

    public Product getProduct(char SKU) {
        return this.products.get(SKU);
    }
}

