package com.example.fitness.membership;

public class BasicMembership implements Membership {
    @Override public double getMonthlyPrice() { return 29.0; }
    @Override public String getDescription() { return "Basic (тренажёрный зал, будни до 17:00)"; }
}
