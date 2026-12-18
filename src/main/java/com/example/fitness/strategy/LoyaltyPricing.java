package com.example.fitness.strategy;

import com.example.fitness.member.Member;
import org.springframework.stereotype.Component;

/** Скидка за лояльность: 1% за каждые 3 месяца в клубе, максимум 15%. */
@Component
public class LoyaltyPricing implements PricingStrategy {
    @Override
    public double apply(double total, int months, Member member) {
        double percent = Math.min(15, member.getMonthsInClub() / 3);
        return total * (1 - percent / 100.0);
    }
    @Override public String getCode() { return "LOYALTY"; }
    @Override public String getName() { return "Скидка за стаж (до 15%)"; }
}
