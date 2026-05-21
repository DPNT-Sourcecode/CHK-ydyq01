package io.accelerate.builders;

import io.accelerate.solutions.CHK.Product;
import io.accelerate.solutions.CHK.Supermarket;

import java.util.HashMap;

public class SupermarketBuilder {
    private HashMap<Character, Product> products = new HashMap<>();

    public SupermarketBuilder addProduct(Product product) {
        this.products.put(product.getSKU(), product);
        return this;
    }

    public Supermarket build() {
        return new Supermarket(this.products);
    }
}
