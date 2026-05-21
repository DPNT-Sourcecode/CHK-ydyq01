package io.accelerate.solutions.CHK;

public class Product {

    private Character SKU;

    private Integer price;

    private Promotion promotion;

    public Product(Character SKU, Integer price) {
        this.SKU = SKU;
        this.price = price;
    }

    public Character getSKU() {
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
}

