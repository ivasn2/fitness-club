package com.example.fitness.service;

import com.example.fitness.decorator.GroupClassesDecorator;
import com.example.fitness.decorator.PersonalTrainerDecorator;
import com.example.fitness.decorator.SaunaDecorator;
import com.example.fitness.factory.MembershipFactory;
import com.example.fitness.member.Member;
import com.example.fitness.membership.Membership;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Сценарий выдачи абонемента: Factory Method создаёт основу, Decorator добавляет услуги. */
@Service
public class MembershipService {
    private final MemberService members;
    private final Map<String, MembershipFactory> factories;

    public MembershipService(MemberService members, List<MembershipFactory> factories) {
        this.members = members;
        this.factories = factories.stream().collect(Collectors.toUnmodifiableMap(
                factory -> factory.getType().toUpperCase(), Function.identity()));
    }

    public Membership issueMembership(int memberId, String type, List<String> extras) {
        MembershipFactory factory = factories.get(type.toUpperCase());
        if (factory == null) throw new IllegalArgumentException("Неизвестный тип абонемента: " + type);

        Member member = members.getMember(memberId);
        Membership membership = factory.issueFor(member);
        for (String extra : extras == null ? List.<String>of() : extras) {
            membership = switch (extra.toUpperCase()) {
                case "TRAINER" -> new PersonalTrainerDecorator(membership);
                case "SAUNA" -> new SaunaDecorator(membership);
                case "GROUP" -> new GroupClassesDecorator(membership);
                default -> throw new IllegalArgumentException("Неизвестная услуга: " + extra);
            };
        }
        member.setMembership(membership);
        return membership;
    }
}
