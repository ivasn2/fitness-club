package com.example.fitness.factory;

import com.example.fitness.membership.Membership;
import com.example.fitness.membership.PremiumMembership;
import org.springframework.stereotype.Component;

@Component
public class PremiumMembershipFactory extends MembershipFactory {
    @Override protected Membership createMembership() { return new PremiumMembership(); }
    @Override public String getType() { return "PREMIUM"; }
}
