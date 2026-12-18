package com.example.fitness;

import com.example.fitness.member.Member;
import com.example.fitness.membership.PremiumMembership;
import com.example.fitness.strategy.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrategyPatternTest {
    private final PremiumMembership membership = new PremiumMembership();

    @Test
    void regularPricing() {
        Member member = new Member(1, "A", "a@a", 0, false);
        assertEquals(98.0, new PriceCalculator(new RegularPricing()).calculateTotal(membership, 2, member));
    }

    @Test
    void studentGetsTwentyPercentOff() {
        Member student = new Member(1, "A", "a@a", 0, true);
        assertEquals(78.4, new PriceCalculator(new StudentPricing()).calculateTotal(membership, 2, student));
    }

    @Test
    void strategyCanBeSwappedAtRuntime() {
        Member member = new Member(1, "A", "a@a", 0, false);
        PriceCalculator calculator = new PriceCalculator(new RegularPricing());
        double regular = calculator.calculateTotal(membership, 12, member);
        calculator.setStrategy(new PrepaidPricing());
        assertTrue(calculator.calculateTotal(membership, 12, member) < regular);
        assertEquals(470.4, calculator.calculateTotal(membership, 12, member));
    }

    @Test
    void loyaltyDiscountIsCapped() {
        Member veteran = new Member(1, "A", "a@a", 120, false);
        assertEquals(49.0 * 0.85,
                new PriceCalculator(new LoyaltyPricing()).calculateTotal(membership, 1, veteran), 0.01);
    }
}
