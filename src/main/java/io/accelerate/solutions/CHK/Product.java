package io.accelerate.solutions.CHK;

public class Product {

    private char SKU;

    private Integer price;

    private Promotion promotion;

    public Product(char SKU, Integer price) {
        this.SKU = SKU;
        this.price = price;
    }

    public Product(char SKU, Integer price, Promotion promotion) {
        this.SKU = SKU;
        this.price = price;
        this.promotion = promotion;
    }

    public char getSKU() {
        return SKU;
    }

    public Integer getPrice() {
        return price;
    }

    public Promotion getPromotion() {
        return promotion;
    }

    public void setPromotion(Promotion promotion) {
        this.promotion = promotion;
    }

    public int Get
}

