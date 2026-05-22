package io.accelerate.solutions.CHK.domain;

import java.util.HashMap;

public record PromotionGroupApplyResult(HashMap<Character, Integer> updatedBasket, int price) {}
