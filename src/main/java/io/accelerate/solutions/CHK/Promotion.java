package io.accelerate.solutions.CHK;

public class Promotion {

    private Integer requiredItems;

    private Integer price;

    public Promotion(Integer requiredItems, Integer price) {
        this.requiredItems = requiredItems;
        this.price = price;
    }

    public Integer getRequiredItems() {
        return requiredItems;
    }

    public Integer getPrice() {
        return price;
    }
}

