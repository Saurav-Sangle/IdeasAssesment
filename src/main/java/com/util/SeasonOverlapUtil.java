package com.util;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SeasonOverlapUtil {

    public boolean isOverlapping(LocalDate existingStart,
                                 LocalDate existingEnd,
                                 LocalDate newStart,
                                 LocalDate newEnd) {

        boolean case1 = newStart.isAfter(existingStart)
                && newStart.isBefore(existingEnd);

        boolean case2 = newEnd.isAfter(existingStart)
                && newEnd.isBefore(existingEnd);

        boolean case3 = newStart.isBefore(existingStart)
                && newEnd.isAfter(existingEnd);

        boolean case4 = newStart.isEqual(existingStart)
                && newEnd.isEqual(existingEnd);

        return case1 || case2 || case3 || case4;
    }
}