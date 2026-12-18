package com.example.fitness.strategy;

import com.example.fitness.member.Member;

/** Strategy: взаимозаменяемый алгоритм расчёта скидки. */
public interface PricingStrategy {
    double apply(double total, int months, Member member);
    String getCode();
    String getName();
}
