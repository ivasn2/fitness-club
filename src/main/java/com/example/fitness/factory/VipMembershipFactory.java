package com.example.fitness.factory;

import com.example.fitness.membership.Membership;
import com.example.fitness.membership.VipMembership;
import org.springframework.stereotype.Component;

@Component
public class VipMembershipFactory extends MembershipFactory {
    @Override protected Membership createMembership() { return new VipMembership(); }
    @Override public String getType() { return "VIP"; }
}
