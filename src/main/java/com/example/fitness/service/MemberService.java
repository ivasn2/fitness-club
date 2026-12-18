package com.example.fitness.service;

import com.example.fitness.config.IdGenerator;
import com.example.fitness.member.Member;
import com.example.fitness.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.NoSuchElementException;

/** Сценарии создания и получения участников. */
@Service
public class MemberService {
    private final MemberRepository repository;
    private final IdGenerator ids;

    public MemberService(MemberRepository repository, IdGenerator ids) {
        this.repository = repository;
        this.ids = ids;
    }

    public Member addMember(String name, String email, int monthsInClub, boolean student) {
        Member member = new Member(ids.nextId(), name, email, monthsInClub, student);
        repository.save(member);
        return member;
    }

    public Member getMember(int id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Участник не найден: " + id));
    }

    public Collection<Member> getMembers() { return repository.findAll(); }
}
