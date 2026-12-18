package com.example.fitness.service;

import com.example.fitness.member.Member;
import com.example.fitness.strategy.PriceCalculator;
import com.example.fitness.strategy.PricingStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Подбирает Strategy по коду и запускает расчёт стоимости. */
@Service
public class PricingService {
    private final MemberService members;
    private final Map<String, PricingStrategy> strategies;

    public PricingService(MemberService members, List<PricingStrategy> strategies) {
        this.members = members;
        this.strategies = strategies.stream().collect(Collectors.toUnmodifiableMap(
                strategy -> strategy.getCode().toUpperCase(), Function.identity()));
    }

    public double calculatePrice(int memberId, int months, String strategyName) {
        Member member = members.getMember(memberId);
        if (member.getMembership() == null) throw new IllegalStateException("У участника нет абонемента");
        PricingStrategy strategy = strategies.get(strategyName.toUpperCase());
        if (strategy == null) throw new IllegalArgumentException("Неизвестная стратегия: " + strategyName);
        return new PriceCalculator(strategy).calculateTotal(member.getMembership(), months, member);
    }
}
