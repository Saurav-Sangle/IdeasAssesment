package com.repository;

import com.entity.Seasons;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface SeasonOperations {
    public List<Seasons> validateSeasonDate(LocalDate startDate, LocalDate endDate);
}


