package com.example.fitness.state;

import com.example.fitness.booking.Booking;

public class PendingState implements BookingState {
    @Override
    public void confirm(Booking booking) {
        booking.setState(new ConfirmedState());
        booking.getMember().update("Бронь на «" + booking.getWorkoutClass().getTitle() + "» подтверждена");
    }
    @Override public void cancel(Booking booking) { booking.setState(new CancelledState()); }
    @Override public void attend(Booking booking) {
        throw new IllegalStateException("Нельзя отметить посещение: бронь не подтверждена");
    }
    @Override public String getName() { return "PENDING"; }
}
