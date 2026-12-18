package com.example.fitness.repository;

import com.example.fitness.member.Member;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/** In-memory repository участников. Хранилище не содержит прикладных сценариев. */
@Repository
public class MemberRepository {
    private final ConcurrentMap<Integer, Member> members = new ConcurrentHashMap<>();

    public void save(Member member) { members.put(member.getId(), member); }
    public Optional<Member> findById(int id) { return Optional.ofNullable(members.get(id)); }
    public Collection<Member> findAll() { return members.values(); }
}
