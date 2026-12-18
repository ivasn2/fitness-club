package com.example.fitness.state;

import com.example.fitness.booking.Booking;

public class CancelledState implements BookingState {
    @Override public void confirm(Booking booking) { throw new IllegalStateException("Бронь отменена"); }
    @Override public void cancel(Booking booking) { throw new IllegalStateException("Бронь уже отменена"); }
    @Override public void attend(Booking booking) { throw new IllegalStateException("Бронь отменена"); }
    @Override public String getName() { return "CANCELLED"; }
}
