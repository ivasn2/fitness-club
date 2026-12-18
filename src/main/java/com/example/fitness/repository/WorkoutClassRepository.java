package com.example.fitness.repository;

import com.example.fitness.workout.WorkoutClass;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class WorkoutClassRepository {
    private final ConcurrentMap<Integer, WorkoutClass> classes = new ConcurrentHashMap<>();

    public void save(WorkoutClass workoutClass) { classes.put(workoutClass.getId(), workoutClass); }
    public Optional<WorkoutClass> findById(int id) { return Optional.ofNullable(classes.get(id)); }
    public Collection<WorkoutClass> findAll() { return classes.values(); }
}
