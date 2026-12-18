package com.example.fitness.membership;

public class PremiumMembership implements Membership {
    @Override public double getMonthlyPrice() { return 49.0; }
    @Override public String getDescription() { return "Premium (зал без ограничений по времени)"; }
}
