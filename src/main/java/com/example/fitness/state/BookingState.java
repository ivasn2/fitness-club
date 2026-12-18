package com.example.fitness.state;

import com.example.fitness.booking.Booking;

/** Интерфейс состояний жизненного цикла брони. */
public interface BookingState {
    void confirm(Booking booking);
    void cancel(Booking booking);
    void attend(Booking booking);
    String getName();
}
