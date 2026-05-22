package io.accelerate.solutions.CHK.domain;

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
                .filter(p -> count >= p.getRequiredItems() && Objects.isNull(p.getFreeProduct()))
                .max(Comparator.comparingInt(Promotion::getRequiredItems));

        // when this amount of products doesn't fit in any promotion, we just calculate the price without promotions
        if (optionalPromotion.isEmpty()) {
            return count * this.price;
        }

        Promotion promotion = optionalPromotion.get();

        int applyDiscount = count / promotion.getRequiredItems();
        int extra = count % promotion.getRequiredItems();

        // calculate the price for products that fits the promotion
        int promotionPrice = applyDiscount * promotion.getPrice();

        int extraProductsPrice = 0;
        // check if there is any products left over after applying the discount
        if (extra > 0) {
            // search recursively for others promotions that fit these products
            extraProductsPrice = this.getBasketPrice(extra);
        }

        return promotionPrice + extraProductsPrice;
    }

    public HashMap<Character, Integer> getFreeProductsReward(int count) {
        if (count <= 0) {
            return new HashMap<>();
        }

        if (promotions == null || promotions.isEmpty()) {
            return new HashMap<>();
        }

        Optional<Promotion> optionalPromotion = promotions
                .stream()
                .filter(p -> count >= p.getRequiredItems() && !Objects.isNull(p.getFreeProduct()))
                .max(Comparator.comparingInt(Promotion::getRequiredItems));

        // when this amount of products doesn't fit in any promotion that
        // gives the client a free product, we just return an empty hashmap
        if (optionalPromotion.isEmpty()) {
            return new HashMap<>();
        }

        Promotion promotion = optionalPromotion.get();

        int applyDiscount = count / promotion.getRequiredItems();
        int extra = count % promotion.getRequiredItems();

        HashMap<Character, Integer> freeProducts = new HashMap<>();
        freeProducts.put(promotion.getFreeProduct().getSKU(), applyDiscount); // promotion.getFreeProduct() is always true, already verified on filter

        if (extra > 0) {
            HashMap<Character, Integer> extraFreeProducts = getFreeProductsReward(extra);
            extraFreeProducts.forEach((sku, extraCount) -> freeProducts.merge(sku, extraCount, Integer::sum));
        }

        return freeProducts;
    }
}

