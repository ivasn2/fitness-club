package com.example.fitness.factory;

import com.example.fitness.membership.BasicMembership;
import com.example.fitness.membership.Membership;
import org.springframework.stereotype.Component;

@Component
public class BasicMembershipFactory extends MembershipFactory {
    @Override protected Membership createMembership() { return new BasicMembership(); }
    @Override public String getType() { return "BASIC"; }
}
