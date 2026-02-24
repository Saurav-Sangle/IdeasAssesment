package com.service;

import com.entity.Seasons;
import com.repository.SeasonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class SeasonServiceIntegrationTest {

    @Autowired
    private SeasonService seasonService;

    @Autowired
    private SeasonRepository seasonRepository;

    @BeforeEach
    void setup() {
        seasonRepository.deleteAll();

        Seasons existing = Seasons.builder()
                .startDate(LocalDate.of(2026, 12, 25))
                .endDate(LocalDate.of(2027, 1, 2))
                .price(200)
                .build();

        seasonRepository.save(existing);
    }

    @Test
    void testNoOverlap() {

        String result = seasonService.checkAndCreateSeason(
                LocalDate.of(2027, 1, 3),
                LocalDate.of(2027, 1, 10),
                300
        );

        assertEquals("Season created successfully", result);
    }

    @Test
    void testOverlap_StartInside() {

        String result = seasonService.checkAndCreateSeason(
                LocalDate.of(2026, 12, 27),
                LocalDate.of(2027, 1, 5),
                300
        );

        assertTrue(result.contains("overlapping"));
    }

    @Test
    void testOverlap_EndInside() {

        String result = seasonService.checkAndCreateSeason(
                LocalDate.of(2026, 12, 20),
                LocalDate.of(2026, 12, 30),
                300
        );

        assertTrue(result.contains("overlapping"));
    }

    @Test
    void testOverlap_FullCover() {

        String result = seasonService.checkAndCreateSeason(
                LocalDate.of(2026, 12, 22),
                LocalDate.of(2027, 1, 5),
                300
        );

        assertTrue(result.contains("overlapping"));
    }

    @Test
    void testOverlap_ExactMatch() {

        String result = seasonService.checkAndCreateSeason(
                LocalDate.of(2026, 12, 25),
                LocalDate.of(2027, 1, 2),
                300
        );

        assertTrue(result.contains("overlapping"));
    }

    @Test
    void testOverlap_PartialEnd() {

        String result = seasonService.checkAndCreateSeason(
                LocalDate.of(2026, 12, 27),
                LocalDate.of(2027, 1, 3),
                300
        );

        assertTrue(result.contains("overlapping"));
    }
}