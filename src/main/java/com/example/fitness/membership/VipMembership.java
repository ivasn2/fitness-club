package com.example.fitness.membership;

public class VipMembership implements Membership {
    @Override public double getMonthlyPrice() { return 89.0; }
    @Override public String getDescription() { return "VIP (зал, бассейн, личный шкафчик)"; }
}
