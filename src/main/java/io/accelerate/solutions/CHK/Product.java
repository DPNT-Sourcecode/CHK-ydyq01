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

        // this func is recursive, this is one of the recursive stop condition
        if (optionalPromotion.isEmpty()) {
            return count * this.price;
        }

        Promotion promotion = optionalPromotion.get();

        int applyDiscount = count / promotion.getRequiredItems();
        int extra = count % promotion.getRequiredItems();

        // calculate the price for products that fits the promotion
        int promotionPrice = applyDiscount * promotion.getPrice();

        int discountFreeProductsPrices = 0;
        if (!Objects.isNull(promotion.getFreeProduct())) {
            discountFreeProductsPrices = applyDiscount * promotion.getFreeProduct().getPrice();
        }

        int extraProductsPrice = 0;
        // check if there is any products left over after applying the discount
        if (extra > 0) {
            // search recursively for others promotions that fit these products
            extraProductsPrice = this.getBasketPrice(extra);
        }

        return promotionPrice + extraProductsPrice - discountFreeProductsPrices;
    }
}


