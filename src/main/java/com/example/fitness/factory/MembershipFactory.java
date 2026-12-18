package com.example.fitness.factory;

import com.example.fitness.member.Member;
import com.example.fitness.membership.Membership;

/** Factory Method: подклассы определяют создаваемый тип абонемента. */
public abstract class MembershipFactory {
    protected abstract Membership createMembership();
    public abstract String getType();

    public Membership issueFor(Member member) {
        Membership membership = createMembership();
        member.setMembership(membership);
        return membership;
    }
}
