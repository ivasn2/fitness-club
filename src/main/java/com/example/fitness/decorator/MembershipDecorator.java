package com.example.fitness.decorator;

import com.example.fitness.membership.Membership;

/** Базовый декоратор абонемента. */
public abstract class MembershipDecorator implements Membership {
    protected final Membership wrapped;

    protected MembershipDecorator(Membership wrapped) {
        this.wrapped = wrapped;
    }

    @Override public double getMonthlyPrice() { return wrapped.getMonthlyPrice(); }
    @Override public String getDescription() { return wrapped.getDescription(); }
}
