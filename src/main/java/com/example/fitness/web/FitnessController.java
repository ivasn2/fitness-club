package com.example.fitness.web;

import com.example.fitness.booking.Booking;
import com.example.fitness.member.Member;
import com.example.fitness.membership.Membership;
import com.example.fitness.service.BookingService;
import com.example.fitness.service.MemberService;
import com.example.fitness.service.MembershipService;
import com.example.fitness.service.PricingService;
import com.example.fitness.service.WorkoutService;
import com.example.fitness.workout.WorkoutClass;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api")
public class FitnessController {
    private final MemberService members;
    private final MembershipService memberships;
    private final PricingService pricing;
    private final WorkoutService workouts;
    private final BookingService bookings;

    public FitnessController(MemberService members, MembershipService memberships, PricingService pricing,
                             WorkoutService workouts, BookingService bookings) {
        this.members = members;
        this.memberships = memberships;
        this.pricing = pricing;
        this.workouts = workouts;
        this.bookings = bookings;
    }

    @PostMapping("/members")
    public Map<String, Object> addMember(@RequestBody Dto.MemberRequest request) {
        Member member = members.addMember(request.name(), request.email(), request.monthsInClub(), request.student());
        return Map.of("id", member.getId(), "name", member.getName());
    }

    @GetMapping("/members")
    public Collection<Map<String, Object>> members() {
        return members.getMembers().stream()
                .map(member -> Map.<String, Object>of("id", member.getId(), "name", member.getName()))
                .toList();
    }

    @GetMapping("/members/{id}/inbox")
    public List<String> inbox(@PathVariable int id) { return members.getMember(id).getInbox(); }

    @PostMapping("/members/{id}/membership")
    public Dto.MembershipView issue(@PathVariable int id, @RequestBody Dto.MembershipRequest request) {
        Membership membership = memberships.issueMembership(id, request.type(), request.extras());
        return new Dto.MembershipView(membership.getDescription(), membership.getMonthlyPrice());
    }

    @GetMapping("/members/{id}/price")
    public Dto.PriceView price(@PathVariable int id, @RequestParam int months,
                               @RequestParam(defaultValue = "REGULAR") String strategy) {
        return new Dto.PriceView(strategy, months, pricing.calculatePrice(id, months, strategy));
    }

    @PostMapping("/classes")
    public Map<String, Object> addClass(@RequestBody Dto.ClassRequest request) {
        WorkoutClass workoutClass = workouts.addClass(request.title(), request.trainer(), request.start(), request.capacity());
        return Map.of("id", workoutClass.getId(), "title", workoutClass.getTitle());
    }

    @PutMapping("/classes/{id}/reschedule")
    public void reschedule(@PathVariable int id, @RequestBody Dto.RescheduleRequest request) {
        workouts.rescheduleClass(id, request.newStart());
    }

    @DeleteMapping("/classes/{id}")
    public void cancelClass(@PathVariable int id) { workouts.cancelClass(id); }

    @PostMapping("/bookings")
    public Dto.BookingView book(@RequestBody Dto.BookingRequest request) {
        return view(bookings.book(request.memberId(), request.classId()));
    }

    @PostMapping("/bookings/{id}/confirm")
    public Dto.BookingView confirm(@PathVariable int id) {
        Booking booking = bookings.getBooking(id);
        booking.confirm();
        return view(booking);
    }

    @PostMapping("/bookings/{id}/cancel")
    public Dto.BookingView cancel(@PathVariable int id) {
        Booking booking = bookings.getBooking(id);
        booking.cancel();
        return view(booking);
    }

    @PostMapping("/bookings/{id}/attend")
    public Dto.BookingView attend(@PathVariable int id) {
        Booking booking = bookings.getBooking(id);
        booking.attend();
        return view(booking);
    }

    private Dto.BookingView view(Booking booking) {
        return new Dto.BookingView(booking.getId(), booking.getMember().getId(),
                booking.getWorkoutClass().getId(), booking.getState().getName());
    }

    @ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
    public ResponseEntity<Map<String, String>> badRequest(RuntimeException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> notFound(NoSuchElementException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", exception.getMessage()));
    }
}
