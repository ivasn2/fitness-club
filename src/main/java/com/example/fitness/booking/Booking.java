package com.example.fitness.booking;

import com.example.fitness.member.Member;
import com.example.fitness.state.BookingState;
import com.example.fitness.state.PendingState;
import com.example.fitness.workout.WorkoutClass;

/** Контекст State: делегирует операции текущему состоянию брони. */
public class Booking {
    private final int id;
    private final Member member;
    private final WorkoutClass workoutClass;
    private BookingState state = new PendingState();

    public Booking(int id, Member member, WorkoutClass workoutClass) {
        this.id = id;
        this.member = member;
        this.workoutClass = workoutClass;
    }

    public void confirm() { state.confirm(this); }
    public void cancel() { state.cancel(this); }
    public void attend() { state.attend(this); }

    public void setState(BookingState state) { this.state = state; }
    public BookingState getState() { return state; }
    public int getId() { return id; }
    public Member getMember() { return member; }
    public WorkoutClass getWorkoutClass() { return workoutClass; }
}
