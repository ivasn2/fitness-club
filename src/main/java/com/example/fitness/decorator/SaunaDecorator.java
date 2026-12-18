package com.example.fitness.decorator;

import com.example.fitness.membership.Membership;

public class SaunaDecorator extends MembershipDecorator {
    public SaunaDecorator(Membership wrapped) { super(wrapped); }
    @Override public double getMonthlyPrice() { return wrapped.getMonthlyPrice() + 15.0; }
    @Override public String getDescription() { return wrapped.getDescription() + ", + сауна"; }
}
