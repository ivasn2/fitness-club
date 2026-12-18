package com.example.fitness;

import com.example.fitness.decorator.PersonalTrainerDecorator;
import com.example.fitness.decorator.SaunaDecorator;
import com.example.fitness.membership.BasicMembership;
import com.example.fitness.membership.Membership;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorPatternTest {
    @Test
    void decoratorsAddPriceAndDescription() {
        Membership membership = new SaunaDecorator(new PersonalTrainerDecorator(new BasicMembership()));
        assertEquals(29.0 + 40.0 + 15.0, membership.getMonthlyPrice());
        assertTrue(membership.getDescription().contains("персональный тренер"));
        assertTrue(membership.getDescription().contains("сауна"));
    }

    @Test
    void baseMembershipIsUnchanged() {
        Membership base = new BasicMembership();
        new SaunaDecorator(base);
        assertEquals(29.0, base.getMonthlyPrice());
    }
}
