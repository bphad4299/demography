package com.demography.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demography.entity.DemographicData;
import com.demography.repository.DemographicDataRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/demography")
@Tag(name = "Demography", description = "Endpoints for filtering demographic data")
public class DemographyController {

	@Autowired
    private final DemographicDataRepository repository;

    @Autowired
    public DemographyController(DemographicDataRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/filter")
    @Operation(summary = "Filter demographic data", description = "Retrieves a list of demographic records based on optional filter criteria.")
    public List<DemographicData> filterData(
        @Parameter(description = "Country code (e.g., 'US', 'CA')") @RequestParam(required = false) String country,
        @Parameter(description = "Minimum age of the person") @RequestParam(required = false) Integer minAge,
        @Parameter(description = "Maximum age of the person") @RequestParam(required = false) Integer maxAge,
        @Parameter(description = "Start date for registration (yyyy-MM-dd)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @Parameter(description = "End date for registration (yyyy-MM-dd)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        return repository.filterData(maxAge, minAge, country, startDate, endDate);
    }
}

