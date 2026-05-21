package io.accelerate.solutions.CHK;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Product {

    private char SKU;

    private int price;

    private List<Promotion> promotions = new ArrayList<>();

    public Product(char SKU, int price) {
        this.SKU = SKU;
        this.price = price;
    }

    public Product(char SKU, int price, List<Promotion> promotions) {
        this.SKU = SKU;
        this.price = price;
        this.promotions = promotions;
    }

    public char getSKU() {
        return SKU;
    }

    public int getPrice() {
        return price;
    }

    public List<Promotion> getPromotions() {
        return promotions;
    }

    public void setPromotions(List<Promotion> promotions) {
        this.promotions = promotions;
    }

    public int getBasketPrice(int count) {
        if (count <= 0) {
            return 0;
        }

        if (promotions == null || promotions.isEmpty()) {
            return count * this.price;
        }

        Promotion promotion = promotions
                .stream()
                .filter(p -> count >= p.getRequiredItems())
                .sorted(

        int applyDiscount = count / promotion.getRequiredItems();
        int extra = count % promotion.getRequiredItems();

        int promotionPrice = applyDiscount * promotion.getPrice();
        int extraProductsPrice = extra * this.price;

        return promotionPrice + extraProductsPrice;
    }
}



