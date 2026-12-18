package com.example.fitness.notification;

/** Издатель уведомлений. */
public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers(String message);
}
