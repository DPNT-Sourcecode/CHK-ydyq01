package io.accelerate.utils;

import io.accelerate.solutions.CHK.Product;
import io.accelerate.solutions.CHK.Promotion;
import io.accelerate.solutions.CHK.Supermarket;

import java.util.HashMap;

public class SupermarketBuilder {

    private HashMap<Character, Product> products;

    

    public Supermarket createSupermarket() {
        Product A = new Product('A', 50, new Promotion(3, 130));
        Product B = new Product('B', 30, new Promotion(2, 45));
        Product C = new Product('C', 20);
        Product D = new Product('D', 15);

        Supermarket supermarket = new Supermarket();

        supermarket.addProduct(A);
        supermarket.addProduct(B);
        supermarket.addProduct(C);
        supermarket.addProduct(D);

        return supermarket;
    }
}

