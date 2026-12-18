package com.example.fitness.strategy;

import com.example.fitness.member.Member;
import org.springframework.stereotype.Component;

/** Скидка за предоплату: 10% от 6 мес., 20% от 12 мес. */
@Component
public class PrepaidPricing implements PricingStrategy {
    @Override
    public double apply(double total, int months, Member member) {
        if (months >= 12) return total * 0.8;
        if (months >= 6) return total * 0.9;
        return total;
    }
    @Override public String getCode() { return "PREPAID"; }
    @Override public String getName() { return "Скидка за предоплату"; }
}
