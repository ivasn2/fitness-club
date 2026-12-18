package com.example.fitness;

import com.example.fitness.member.Member;
import com.example.fitness.workout.WorkoutClass;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ObserverPatternTest {
    private final LocalDateTime time = LocalDateTime.of(2026, 1, 10, 18, 0);

    @Test
    void subscribersReceiveRescheduleAndCancel() {
        WorkoutClass yoga = new WorkoutClass(1, "Йога", "Мария", time, 10);
        Member first = new Member(1, "A", "a@a", 0, false);
        Member second = new Member(2, "B", "b@b", 0, false);
        yoga.attach(first);
        yoga.attach(second);
        yoga.reschedule(time.plusDays(1));
        yoga.cancel();
        assertEquals(2, first.getInbox().size());
        assertEquals(2, second.getInbox().size());
        assertTrue(first.getInbox().get(0).contains("перенесено"));
        assertTrue(first.getInbox().get(1).contains("отменено"));
    }

    @Test
    void detachedObserverGetsNothing() {
        WorkoutClass yoga = new WorkoutClass(1, "Йога", "Мария", time, 10);
        Member member = new Member(1, "A", "a@a", 0, false);
        yoga.attach(member);
        yoga.detach(member);
        yoga.cancel();
        assertTrue(member.getInbox().isEmpty());
    }

    @Test
    void doubleAttachDoesNotDuplicate() {
        WorkoutClass yoga = new WorkoutClass(1, "Йога", "Мария", time, 10);
        Member member = new Member(1, "A", "a@a", 0, false);
        yoga.attach(member);
        yoga.attach(member);
        assertEquals(1, yoga.getObserverCount());
    }
}
