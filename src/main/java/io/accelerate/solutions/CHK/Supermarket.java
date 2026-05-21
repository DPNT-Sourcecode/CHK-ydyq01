package io.accelerate.solutions.CHK;

import java.util.HashMap;

public class Supermarket {

    private HashMap<Character, Product> products;

    public Supermarket(HashMap<Character, Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        this.products.put(product.getSKU(), product);
    }

    public Product getProduct(char SKU) {
        return this.products.get(SKU);
    }
}


