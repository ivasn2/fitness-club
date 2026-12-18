package com.example.fitness.repository;

import com.example.fitness.booking.Booking;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class BookingRepository {
    private final ConcurrentMap<Integer, Booking> bookings = new ConcurrentHashMap<>();

    public void save(Booking booking) { bookings.put(booking.getId(), booking); }
    public Optional<Booking> findById(int id) { return Optional.ofNullable(bookings.get(id)); }
    public Collection<Booking> findAll() { return bookings.values(); }
}
