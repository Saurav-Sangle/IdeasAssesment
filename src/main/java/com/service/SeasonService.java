package com.service;

import com.entity.Seasons;
import com.repository.SeasonRepository;
import com.util.SeasonOverlapUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeasonService {

    private final SeasonRepository repository;
    private final SeasonOverlapUtil overlapUtil;

    public String checkAndCreateSeason(LocalDate newStart,
                                       LocalDate newEnd,
                                       Integer price) {

        if (newEnd.isBefore(newStart)) {
            return "End date cannot be before start date";
        }

        List<Seasons> existingSeasons = repository.findAll();

        for (Seasons season : existingSeasons) {

            boolean overlap = overlapUtil.isOverlapping(
                    season.getStartDate(),
                    season.getEndDate(),
                    newStart,
                    newEnd
            );

            if (overlap) {
                return "Season is overlapping with existing season ID: "
                        + season.getId();
            }
        }

        // No overlap → create new season
        repository.save(
                Seasons.builder()
                        .startDate(newStart)
                        .endDate(newEnd)
                        .price(price)
                        .build()
        );

        return "Season created successfully";
    }
}