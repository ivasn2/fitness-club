package com.example.fitness.decorator;

import com.example.fitness.membership.Membership;

public class GroupClassesDecorator extends MembershipDecorator {
    public GroupClassesDecorator(Membership wrapped) { super(wrapped); }
    @Override public double getMonthlyPrice() { return wrapped.getMonthlyPrice() + 20.0; }
    @Override public String getDescription() { return wrapped.getDescription() + ", + групповые занятия"; }
}
