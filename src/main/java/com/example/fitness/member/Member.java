package com.example.fitness.member;

import com.example.fitness.membership.Membership;
import com.example.fitness.notification.Observer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Участник клуба и конкретный Observer: сохраняет уведомления во входящих. */
public class Member implements Observer {
    private final int id;
    private final String name;
    private final String email;
    private final int monthsInClub;
    private final boolean student;
    private Membership membership;
    private final List<String> inbox = new ArrayList<>();

    public Member(int id, String name, String email, int monthsInClub, boolean student) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.monthsInClub = monthsInClub;
        this.student = student;
    }

    @Override
    public void update(String message) {
        inbox.add(message);
    }

    public List<String> getInbox() { return Collections.unmodifiableList(inbox); }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getMonthsInClub() { return monthsInClub; }
    public boolean isStudent() { return student; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
}
