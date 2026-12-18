package com.example.fitness.state;

import com.example.fitness.booking.Booking;

public class ConfirmedState implements BookingState {
    @Override public void confirm(Booking booking) { throw new IllegalStateException("Бронь уже подтверждена"); }
    @Override
    public void cancel(Booking booking) {
        booking.setState(new CancelledState());
        booking.getMember().update("Бронь на «" + booking.getWorkoutClass().getTitle() + "» отменена");
    }
    @Override public void attend(Booking booking) { booking.setState(new AttendedState()); }
    @Override public String getName() { return "CONFIRMED"; }
}
