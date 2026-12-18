package com.example.fitness.service;

import com.example.fitness.config.IdGenerator;
import com.example.fitness.repository.WorkoutClassRepository;
import com.example.fitness.workout.WorkoutClass;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.NoSuchElementException;

/** Сценарии управления групповыми занятиями. */
@Service
public class WorkoutService {
    private final WorkoutClassRepository repository;
    private final IdGenerator ids;

    public WorkoutService(WorkoutClassRepository repository, IdGenerator ids) {
        this.repository = repository;
        this.ids = ids;
    }

    public WorkoutClass addClass(String title, String trainer, LocalDateTime start, int capacity) {
        WorkoutClass workoutClass = new WorkoutClass(ids.nextId(), title, trainer, start, capacity);
        repository.save(workoutClass);
        return workoutClass;
    }

    public WorkoutClass getClass(int id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Занятие не найдено: " + id));
    }

    public Collection<WorkoutClass> getClasses() { return repository.findAll(); }
    public void rescheduleClass(int classId, LocalDateTime newStart) { getClass(classId).reschedule(newStart); }
    public void cancelClass(int classId) { getClass(classId).cancel(); }
}
