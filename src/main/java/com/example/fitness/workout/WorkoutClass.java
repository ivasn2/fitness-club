package com.example.fitness.workout;

import com.example.fitness.notification.Observer;
import com.example.fitness.notification.Subject;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Групповое занятие; выступает Subject в паттерне Observer. */
public class WorkoutClass implements Subject {
    private final int id;
    private final String title;
    private final String trainer;
    private final int capacity;
    private LocalDateTime startTime;
    private boolean cancelled;
    private final List<Observer> observers = new ArrayList<>();

    public WorkoutClass(int id, String title, String trainer, LocalDateTime startTime, int capacity) {
        this.id = id;
        this.title = title;
        this.trainer = trainer;
        this.startTime = startTime;
        this.capacity = capacity;
    }

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) observers.add(observer);
    }

    @Override public void detach(Observer observer) { observers.remove(observer); }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : new ArrayList<>(observers)) observer.update(message);
    }

    public void reschedule(LocalDateTime newStart) {
        LocalDateTime old = startTime;
        startTime = newStart;
        notifyObservers("Занятие «" + title + "» перенесено с " + old + " на " + newStart);
    }

    public void cancel() {
        cancelled = true;
        notifyObservers("Занятие «" + title + "» (" + startTime + ") отменено");
    }

    public int getObserverCount() { return observers.size(); }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getTrainer() { return trainer; }
    public int getCapacity() { return capacity; }
    public LocalDateTime getStartTime() { return startTime; }
    public boolean isCancelled() { return cancelled; }
}
