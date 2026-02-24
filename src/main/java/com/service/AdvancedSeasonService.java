package com.service;

import com.entity.Seasons;
import com.repository.AdvancedSeasonRepository;
import com.util.SeasonOverlapUtil;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdvancedSeasonService {

    private final AdvancedSeasonRepository repository;
    private final SeasonOverlapUtil overlapUtil;

    @Transactional
    public String splitSeason(LocalDate newStart,
                              LocalDate newEnd,
                              Integer newPrice) {

        if (newEnd.isBefore(newStart)) {
            return "End date cannot be before start date";
        }

        List<Seasons> seasons = repository.findAll();

        for (Seasons existing : seasons) {

            LocalDate existingStart = existing.getStartDate();
            LocalDate existingEnd = existing.getEndDate();
            Integer oldPrice = existing.getPrice();

            boolean overlap = overlapUtil.isOverlapping(
                    existingStart,
                    existingEnd,
                    newStart,
                    newEnd
            );

            if (overlap) {

                repository.delete(existing);

                // 1️⃣ Left Slice
                if (newStart.isAfter(existingStart)) {
                    repository.save(
                            Seasons.builder()
                                    .startDate(existingStart)
                                    .endDate(newStart)
                                    .price(oldPrice)
                                    .build()
                    );
                }

                // 2️⃣ Middle Slice (Client Price)
                repository.save(
                        Seasons.builder()
                                .startDate(newStart)
                                .endDate(newEnd)
                                .price(newPrice)
                                .build()
                );

                // 3️⃣ Right Slice
                if (newEnd.isBefore(existingEnd)) {
                    repository.save(
                            Seasons.builder()
                                    .startDate(newEnd)
                                    .endDate(existingEnd)
                                    .price(oldPrice)
                                    .build()
                    );
                }

                return "Season split and updated successfully";
            }
        }

        // No overlap → create normally
        repository.save(
                Seasons.builder()
                        .startDate(newStart)
                        .endDate(newEnd)
                        .price(newPrice)
                        .build()
        );

        return "Season created successfully";
    }
}