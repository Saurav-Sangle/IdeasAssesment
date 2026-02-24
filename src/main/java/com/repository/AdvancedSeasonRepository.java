package com.repository;

import com.entity.Seasons;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdvancedSeasonRepository extends JpaRepository<Seasons, Long> {
}