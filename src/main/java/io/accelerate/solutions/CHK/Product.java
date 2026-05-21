package io.accelerate.solutions.CHK;

import java.util.*;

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

        Optional<Promotion> optionalPromotion = promotions
                .stream()
                .filter(p -> count >= p.getRequiredItems())
                .max(Comparator.comparingInt(Promotion::getRequiredItems));

        if (optionalPromotion.isEmpty()) {
            return count * this.price;
        }

        Promotion promotion = optionalPromotion.get();

        int applyDiscount = count / promotion.getRequiredItems();
        int extra = count % promotion.getRequiredItems();

        int promotionPrice = applyDiscount * promotion.getPrice();
        int extraProductsPrice = 0;
        if (extra > 0) {
            // search for promotions to apply to extra products recursively
            extraProductsPrice = this.getBasketPrice(extra);
        }

        return promotionPrice + extraProductsPrice;
    }
}






