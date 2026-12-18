package com.example.fitness;

import com.example.fitness.factory.BasicMembershipFactory;
import com.example.fitness.factory.MembershipFactory;
import com.example.fitness.factory.VipMembershipFactory;
import com.example.fitness.member.Member;
import com.example.fitness.membership.BasicMembership;
import com.example.fitness.membership.Membership;
import com.example.fitness.membership.VipMembership;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryMethodPatternTest {
    private final Member member = new Member(1, "Тест", "t@t.com", 0, false);

    @Test
    void basicFactoryCreatesBasicMembership() {
        MembershipFactory factory = new BasicMembershipFactory();
        Membership membership = factory.issueFor(member);
        assertInstanceOf(BasicMembership.class, membership);
        assertSame(membership, member.getMembership());
    }

    @Test
    void vipFactoryCreatesVipMembership() {
        Membership membership = new VipMembershipFactory().issueFor(member);
        assertInstanceOf(VipMembership.class, membership);
        assertEquals(89.0, membership.getMonthlyPrice());
    }
}
