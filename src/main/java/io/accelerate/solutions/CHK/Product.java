package io.accelerate.solutions.CHK;

import java.util.Objects;

public class Product {

    private char SKU;

    private int price;

    private Promotion promotion;

    public Product(char SKU, int price) {
        this.SKU = SKU;
        this.price = price;
    }

    public Product(char SKU, int price, Promotion promotion) {
        this.SKU = SKU;
        this.price = price;
        this.promotion = promotion;
    }

    public char getSKU() {
        return SKU;
    }

    public int getPrice() {
        return price;
    }

    public Promotion getPromotion() {
        return promotion;
    }

    public void setPromotion(Promotion promotion) {
        this.promotion = promotion;
    }

    public int getBasketPrice(int count) {
        if (count <= 0) {
            return 0;
        }

        if (Objects.isNull(promotion)) {
            return count * this.price;
        }

        int applyDiscount = count / promotion.getRequiredItems();
        int extra = count % promotion.getRequiredItems();

        int promotionPrice = applyDiscount * promotion.getPrice();
        int extraProductsPrice = extra * this.price;

        return promotionPrice + extraProductsPrice;
    }
}


