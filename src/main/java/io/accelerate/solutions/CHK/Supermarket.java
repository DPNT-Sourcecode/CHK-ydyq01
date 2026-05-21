package io.accelerate.solutions.CHK;

import java.util.HashMap;

public class Supermarket {

    private HashMap<Character, Product> products;

    public Supermarket() {
        this.products = new HashMap<>();
    }

    public void addProduct(Product product) {
        this.products[product.getSKU()] = product;
    }
}


