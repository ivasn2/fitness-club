package com.example.fitness.strategy;

import com.example.fitness.member.Member;
import org.springframework.stereotype.Component;

@Component
public class RegularPricing implements PricingStrategy {
    @Override public double apply(double total, int months, Member member) { return total; }
    @Override public String getCode() { return "REGULAR"; }
    @Override public String getName() { return "Обычная цена"; }
}
