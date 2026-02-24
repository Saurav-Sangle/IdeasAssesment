package com.controller;

import com.service.AdvancedSeasonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/advanced-seasons")
@RequiredArgsConstructor
public class AdvancedSeasonController {

    private final AdvancedSeasonService service;

    @PostMapping("/split")
    public String splitSeason(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @RequestParam Integer price) {

        return service.splitSeason(startDate, endDate, price);
    }
}