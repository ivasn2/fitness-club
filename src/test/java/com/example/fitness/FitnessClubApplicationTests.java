package com.example.fitness;

import com.example.fitness.demo.DemoRunner;
import com.example.fitness.factory.BasicMembershipFactory;
import com.example.fitness.factory.PremiumMembershipFactory;
import com.example.fitness.factory.VipMembershipFactory;
import com.example.fitness.repository.BookingRepository;
import com.example.fitness.repository.MemberRepository;
import com.example.fitness.repository.WorkoutClassRepository;
import com.example.fitness.service.BookingService;
import com.example.fitness.service.MemberService;
import com.example.fitness.service.MembershipService;
import com.example.fitness.service.PricingService;
import com.example.fitness.service.WorkoutService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class FitnessClubApplicationTests {
    @Autowired private ApplicationContext context;

    @Test
    void contextLoadsAndResponsibilitiesAreWired() {
        assertNotNull(context);
        assertNotNull(context.getBean(MemberRepository.class));
        assertNotNull(context.getBean(WorkoutClassRepository.class));
        assertNotNull(context.getBean(BookingRepository.class));
        assertNotNull(context.getBean(MemberService.class));
        assertNotNull(context.getBean(MembershipService.class));
        assertNotNull(context.getBean(PricingService.class));
        assertNotNull(context.getBean(WorkoutService.class));
        assertNotNull(context.getBean(BookingService.class));
        assertNotNull(context.getBean(BasicMembershipFactory.class));
        assertNotNull(context.getBean(PremiumMembershipFactory.class));
        assertNotNull(context.getBean(VipMembershipFactory.class));
        assertNotNull(context.getBean(DemoRunner.class));
    }
}
