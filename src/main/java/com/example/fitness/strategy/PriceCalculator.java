package com.example.fitness.strategy;

import com.example.fitness.member.Member;
import com.example.fitness.membership.Membership;

/** Контекст Strategy: алгоритм можно заменить во время работы. */
public class PriceCalculator {
    private PricingStrategy strategy;

    public PriceCalculator(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PricingStrategy strategy) { this.strategy = strategy; }
    public PricingStrategy getStrategy() { return strategy; }

    public double calculateTotal(Membership membership, int months, Member member) {
        double base = membership.getMonthlyPrice() * months;
        double result = strategy.apply(base, months, member);
        return Math.round(result * 100.0) / 100.0;
    }
}
