package io.accelerate.solutions.CHK.domain;

public class Promotion {

    private Integer requiredItems;

    private Integer price;

    private Product freeProduct;

    public Promotion(Integer requiredItems, Integer price) {
        this.requiredItems = requiredItems;
        this.price = price;
    }

    public Promotion(Integer requiredItems, Integer price, Product freeProduct) {
        this.requiredItems = requiredItems;
        this.price = price;
        this.freeProduct = freeProduct;
    }

    public Integer getRequiredItems() {
        return requiredItems;
    }

    public Integer getPrice() {
        return price;
    }

    public Product getFreeProduct() {
        return freeProduct;
    }
}

