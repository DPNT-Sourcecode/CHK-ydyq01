package io.accelerate.solutions.CHK;

import io.accelerate.builder.SupermarketBuilder;
import io.accelerate.solutions.CHK.domain.*;

import java.util.*;

public class CheckoutSolution {

    private Supermarket supermarket;

    public CheckoutSolution() {
        Product A = new Product('A', 50, List.of(new Promotion(3, 130), new Promotion(5, 200)));
        Product B = new Product('B', 30, List.of(new Promotion(2, 45)));
        Product C = new Product('C', 20);
        Product D = new Product('D', 15);
        Product E = new Product('E', 40, List.of(new Promotion(2, 80, B)));
        Product F = new Product('F', 10, List.of(new Promotion(3, 20, new Product('F', 10))));
        Product G = new Product('G', 20);
        Product H = new Product('H', 10, List.of(new Promotion(5, 45), new Promotion(10, 80)));
        Product I = new Product('I', 35);
        Product J = new Product('J', 60);
        Product K = new Product('K', 70, List.of(new Promotion(2, 120)));
        Product L = new Product('L', 90);
        Product M = new Product('M', 15);
        Product N = new Product('N', 40, List.of(new Promotion(3, 120, M)));
        Product O = new Product('O', 10);
        Product P = new Product('P', 50, List.of(new Promotion(5, 200)));
        Product Q = new Product('Q', 30, List.of(new Promotion(3, 80)));
        Product R = new Product('R', 50, List.of(new Promotion(3, 150, Q)));
        Product S = new Product('S', 20);
        Product T = new Product('T', 20);
        Product U = new Product('U', 40, List.of(new Promotion(4, 120, new Product('U', 40))));
        Product V = new Product('V', 50, List.of(new Promotion(2, 90), new Promotion(3, 130)));
        Product W = new Product('W', 20);
        Product X = new Product('X', 17);
        Product Y = new Product('Y', 20);
        Product Z = new Product('Z', 21);

        PromotionGroup promotionGroup = new PromotionGroup(new LinkedHashSet<>(List.of('Z', 'S', 'T', 'Y', 'X')), 3, 45);

        this.supermarket = new SupermarketBuilder()
                .addProduct(A)
                .addProduct(B)
                .addProduct(C)
                .addProduct(D)
                .addProduct(E)
                .addProduct(F)
                .addProduct(G)
                .addProduct(H)
                .addProduct(I)
                .addProduct(J)
                .addProduct(K)
                .addProduct(L)
                .addProduct(M)
                .addProduct(N)
                .addProduct(O)
                .addProduct(P)
                .addProduct(Q)
                .addProduct(R)
                .addProduct(S)
                .addProduct(T)
                .addProduct(U)
                .addProduct(V)
                .addProduct(W)
                .addProduct(X)
                .addProduct(Y)
                .addProduct(Z)
                .addPromotionGroup(promotionGroup)
                .build();
    }

    public Integer checkout(String skus) {
        if (skus == null) { // should empty basket be illegal?
            return -1;
        }

        if (skus.isBlank()) {
            return 0;
        }

        // Get total amount of each product
        HashMap<Character, Integer> basket = new HashMap<>();
        for (char sku : skus.toCharArray()) {
            basket.merge(sku, 1, Integer::sum);
        }

        // Remove free products rewards from promotions
        HashMap<Character, Integer> freeProducts = new HashMap<>();
        for (Map.Entry<Character, Integer> productCount : basket.entrySet()) {
            char sku =  productCount.getKey();
            int count = productCount.getValue();

            Product product = this.supermarket.getProduct(sku);
            if (Objects.isNull(product))
                return -1;

            HashMap<Character, Integer> actualFreeProducts = product.getFreeProductsReward(count);

            actualFreeProducts.forEach((actualSku, actualCount) -> freeProducts.merge(actualSku, actualCount, Integer::sum));
        }

        // Keep only billable products in basket marking a merge between basket and free products mapping
        for (Map.Entry<Character, Integer> productCount : freeProducts.entrySet()) {
            char sku = productCount.getKey();
            int freeProductCount = productCount.getValue();
            int basketProductCount = basket.getOrDefault(sku, 0);

            int newCount = Math.max(0, basketProductCount - freeProductCount);
            if (newCount > 0) {
                basket.put(sku, newCount);
            } else {
                basket.remove(sku);
            }
        }

        int basketPrice = 0;
        for (PromotionGroup promotionGroup : this.supermarket.getPromotionGroups()) {
            PromotionGroupApplyResult result = promotionGroup.apply(basket);
            basket = result.updatedBasket();
            basketPrice += result.price();
        }

        // Add to total amount the price of each product in basket and applying prices promotions
        for (Map.Entry<Character, Integer> productCount : basket.entrySet()) {
            char sku = productCount.getKey();
            int count = productCount.getValue();

            Product product = this.supermarket.getProduct(sku);
            if (Objects.isNull(product))
                return -1;

            basketPrice += product.getBasketPrice(count);
        }

        return basketPrice;
    }
}

