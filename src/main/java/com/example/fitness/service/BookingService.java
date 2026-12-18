package com.example.fitness.service;

import com.example.fitness.booking.Booking;
import com.example.fitness.config.IdGenerator;
import com.example.fitness.member.Member;
import com.example.fitness.repository.BookingRepository;
import com.example.fitness.workout.WorkoutClass;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/** Сценарии записи на занятия и проверки доступности мест. */
@Service
public class BookingService {
    private final MemberService members;
    private final WorkoutService workouts;
    private final BookingRepository repository;
    private final IdGenerator ids;

    public BookingService(MemberService members, WorkoutService workouts,
                          BookingRepository repository, IdGenerator ids) {
        this.members = members;
        this.workouts = workouts;
        this.repository = repository;
        this.ids = ids;
    }

    public Booking book(int memberId, int classId) {
        Member member = members.getMember(memberId);
        WorkoutClass workoutClass = workouts.getClass(classId);
        if (workoutClass.isCancelled()) throw new IllegalStateException("Занятие отменено");

        long active = repository.findAll().stream()
                .filter(booking -> booking.getWorkoutClass().getId() == classId)
                .filter(booking -> !"CANCELLED".equals(booking.getState().getName()))
                .count();
        if (active >= workoutClass.getCapacity()) throw new IllegalStateException("Мест нет");

        Booking booking = new Booking(ids.nextId(), member, workoutClass);
        repository.save(booking);
        workoutClass.attach(member);
        return booking;
    }

    public Booking getBooking(int id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Бронь не найдена: " + id));
    }

    public List<Booking> getBookings() { return new ArrayList<>(repository.findAll()); }
}
