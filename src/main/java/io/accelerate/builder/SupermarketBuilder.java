package io.accelerate.builder;

import io.accelerate.solutions.CHK.domain.Product;
import io.accelerate.solutions.CHK.domain.Supermarket;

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

