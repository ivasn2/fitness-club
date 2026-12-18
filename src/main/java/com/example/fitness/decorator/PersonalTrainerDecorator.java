package com.example.fitness.decorator;

import com.example.fitness.membership.Membership;

public class PersonalTrainerDecorator extends MembershipDecorator {
    public PersonalTrainerDecorator(Membership wrapped) { super(wrapped); }
    @Override public double getMonthlyPrice() { return wrapped.getMonthlyPrice() + 40.0; }
    @Override public String getDescription() { return wrapped.getDescription() + ", + персональный тренер"; }
}
