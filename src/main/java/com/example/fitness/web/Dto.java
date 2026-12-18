package com.example.fitness.web;

import java.time.LocalDateTime;
import java.util.List;

/** DTO-контракты REST API. */
public final class Dto {
    private Dto() {}
    public record MemberRequest(String name, String email, int monthsInClub, boolean student) {}
    public record MembershipRequest(String type, List<String> extras) {}
    public record ClassRequest(String title, String trainer, LocalDateTime start, int capacity) {}
    public record RescheduleRequest(LocalDateTime newStart) {}
    public record BookingRequest(int memberId, int classId) {}
    public record MembershipView(String description, double monthlyPrice) {}
    public record PriceView(String strategy, int months, double total) {}
    public record BookingView(int id, int memberId, int classId, String state) {}
}
