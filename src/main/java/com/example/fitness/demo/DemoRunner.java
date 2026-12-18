package com.example.fitness.demo;

import com.example.fitness.booking.Booking;
import com.example.fitness.member.Member;
import com.example.fitness.membership.Membership;
import com.example.fitness.service.BookingService;
import com.example.fitness.service.MemberService;
import com.example.fitness.service.MembershipService;
import com.example.fitness.service.PricingService;
import com.example.fitness.service.WorkoutService;
import com.example.fitness.workout.WorkoutClass;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/** Демонстрация пяти паттернов при запуске приложения. */
@Component
public class DemoRunner implements CommandLineRunner {
    private final MemberService members;
    private final MembershipService memberships;
    private final PricingService pricing;
    private final WorkoutService workouts;
    private final BookingService bookings;

    public DemoRunner(MemberService members, MembershipService memberships, PricingService pricing,
                      WorkoutService workouts, BookingService bookings) {
        this.members = members;
        this.memberships = memberships;
        this.pricing = pricing;
        this.workouts = workouts;
        this.bookings = bookings;
    }

    @Override
    public void run(String... args) {
        System.out.println("===== DEMO: фитнес-клуб =====");

        Member anna = members.addMember("Анна", "anna@mail.com", 24, true);
        Member oleg = members.addMember("Олег", "oleg@mail.com", 3, false);

        System.out.println("\n--- 1. Factory Method: выдача абонементов ---");
        Membership annaMembership = memberships.issueMembership(anna.getId(), "PREMIUM", List.of());
        System.out.println("Анна: " + annaMembership.getDescription() + " = " + annaMembership.getMonthlyPrice() + "/мес");

        System.out.println("\n--- 2. Decorator: дополнительные услуги ---");
        Membership olegMembership = memberships.issueMembership(oleg.getId(), "BASIC", List.of("TRAINER", "SAUNA"));
        System.out.println("Олег: " + olegMembership.getDescription() + " = " + olegMembership.getMonthlyPrice() + "/мес");

        System.out.println("\n--- 3. Strategy: расчёт стоимости ---");
        for (String strategy : List.of("REGULAR", "STUDENT", "LOYALTY", "PREPAID")) {
            System.out.printf("Анна, 12 мес, %-8s -> %.2f%n", strategy,
                    pricing.calculatePrice(anna.getId(), 12, strategy));
        }

        System.out.println("\n--- 4. State: жизненный цикл брони ---");
        WorkoutClass yoga = workouts.addClass("Йога", "Мария", LocalDateTime.now().plusDays(1), 10);
        Booking booking = bookings.book(anna.getId(), yoga.getId());
        System.out.println("Создана: " + booking.getState().getName());
        booking.confirm();
        System.out.println("После confirm(): " + booking.getState().getName());
        try {
            booking.confirm();
        } catch (IllegalStateException exception) {
            System.out.println("Повторное confirm() запрещено: " + exception.getMessage());
        }
        booking.attend();
        System.out.println("После attend(): " + booking.getState().getName());

        System.out.println("\n--- 5. Observer: уведомления об изменении занятия ---");
        bookings.book(oleg.getId(), yoga.getId());
        workouts.rescheduleClass(yoga.getId(), LocalDateTime.now().plusDays(2));
        workouts.cancelClass(yoga.getId());
        System.out.println("Входящие Олега: " + oleg.getInbox());
        System.out.println("\n===== DEMO завершено =====");
    }
}
