package com.example.fitness;

import com.example.fitness.booking.Booking;
import com.example.fitness.member.Member;
import com.example.fitness.workout.WorkoutClass;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class StatePatternTest {
    private Booking newBooking() {
        Member member = new Member(1, "A", "a@a", 0, false);
        WorkoutClass workoutClass = new WorkoutClass(1, "Йога", "Мария", LocalDateTime.now(), 5);
        return new Booking(1, member, workoutClass);
    }

    @Test
    void happyPath() {
        Booking booking = newBooking();
        assertEquals("PENDING", booking.getState().getName());
        booking.confirm();
        assertEquals("CONFIRMED", booking.getState().getName());
        booking.attend();
        assertEquals("ATTENDED", booking.getState().getName());
    }

    @Test
    void cannotAttendBeforeConfirm() {
        assertThrows(IllegalStateException.class, () -> newBooking().attend());
    }

    @Test
    void cancelledBookingIsFinal() {
        Booking booking = newBooking();
        booking.cancel();
        assertEquals("CANCELLED", booking.getState().getName());
        assertThrows(IllegalStateException.class, booking::confirm);
        assertThrows(IllegalStateException.class, booking::attend);
    }

    @Test
    void attendedBookingCannotBeCancelled() {
        Booking booking = newBooking();
        booking.confirm();
        booking.attend();
        assertThrows(IllegalStateException.class, booking::cancel);
    }
}
