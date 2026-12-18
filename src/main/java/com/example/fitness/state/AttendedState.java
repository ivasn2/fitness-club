package com.example.fitness.state;

import com.example.fitness.booking.Booking;

public class AttendedState implements BookingState {
    @Override public void confirm(Booking booking) { throw new IllegalStateException("Занятие уже посещено"); }
    @Override public void cancel(Booking booking) { throw new IllegalStateException("Занятие уже посещено"); }
    @Override public void attend(Booking booking) { throw new IllegalStateException("Посещение уже отмечено"); }
    @Override public String getName() { return "ATTENDED"; }
}
