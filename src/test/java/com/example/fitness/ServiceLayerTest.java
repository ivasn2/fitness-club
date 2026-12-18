package com.example.fitness;

import com.example.fitness.config.IdGenerator;
import com.example.fitness.factory.BasicMembershipFactory;
import com.example.fitness.factory.PremiumMembershipFactory;
import com.example.fitness.factory.VipMembershipFactory;
import com.example.fitness.member.Member;
import com.example.fitness.membership.Membership;
import com.example.fitness.repository.BookingRepository;
import com.example.fitness.repository.MemberRepository;
import com.example.fitness.repository.WorkoutClassRepository;
import com.example.fitness.service.BookingService;
import com.example.fitness.service.MemberService;
import com.example.fitness.service.MembershipService;
import com.example.fitness.service.PricingService;
import com.example.fitness.service.WorkoutService;
import com.example.fitness.strategy.LoyaltyPricing;
import com.example.fitness.strategy.PrepaidPricing;
import com.example.fitness.strategy.RegularPricing;
import com.example.fitness.strategy.StudentPricing;
import com.example.fitness.workout.WorkoutClass;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServiceLayerTest {

    @Test
    void membershipAndPricingUseCasesWorkThroughSeparateServices() {
        IdGenerator ids = new IdGenerator();
        MemberService members = new MemberService(new MemberRepository(), ids);
        MembershipService memberships = new MembershipService(members, List.of(
                new BasicMembershipFactory(), new PremiumMembershipFactory(), new VipMembershipFactory()));
        PricingService pricing = new PricingService(members, List.of(
                new RegularPricing(), new StudentPricing(), new LoyaltyPricing(), new PrepaidPricing()));

        Member student = members.addMember("Анна", "anna@mail.com", 24, true);
        Membership membership = memberships.issueMembership(student.getId(), "BASIC", List.of("TRAINER", "SAUNA"));

        assertEquals(84.0, membership.getMonthlyPrice());
        assertEquals(806.4, pricing.calculatePrice(student.getId(), 12, "STUDENT"));
    }

    @Test
    void bookingServiceEnforcesCapacityAndFreesSeatAfterCancellation() {
        IdGenerator ids = new IdGenerator();
        MemberService members = new MemberService(new MemberRepository(), ids);
        WorkoutService workouts = new WorkoutService(new WorkoutClassRepository(), ids);
        BookingService bookings = new BookingService(members, workouts, new BookingRepository(), ids);

        Member first = members.addMember("A", "a@a", 0, false);
        Member second = members.addMember("B", "b@b", 0, false);
        WorkoutClass yoga = workouts.addClass("Йога", "Мария", LocalDateTime.now(), 1);

        var firstBooking = bookings.book(first.getId(), yoga.getId());
        assertThrows(IllegalStateException.class, () -> bookings.book(second.getId(), yoga.getId()));

        firstBooking.cancel();
        bookings.book(second.getId(), yoga.getId());
        assertEquals(2, bookings.getBookings().size());
    }
}
