package io.accelerate.solutions.CHK;

import java.util.HashMap;

public class Supermarket {

    private final HashMap<Character, Product> products;

    public Supermarket() {
        this.products = new HashMap<>();
    }

    public void addProduct(Product product) {
        this.products.put(product.getSKU(), product);
    }
    
    public Product getProduct(char SKU) {
        return this.products.get(SKU);
    }
}

