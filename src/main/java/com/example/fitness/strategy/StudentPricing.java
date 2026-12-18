package com.example.fitness.strategy;

import com.example.fitness.member.Member;
import org.springframework.stereotype.Component;

/** Скидка 20% для студентов. */
@Component
public class StudentPricing implements PricingStrategy {
    @Override
    public double apply(double total, int months, Member member) {
        return member.isStudent() ? total * 0.8 : total;
    }
    @Override public String getCode() { return "STUDENT"; }
    @Override public String getName() { return "Студенческая скидка 20%"; }
}
