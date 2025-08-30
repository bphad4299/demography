package com.demography.repository;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demography.entity.DemographicData;

@Repository
public interface DemographicDataRepository extends JpaRepository<DemographicData, Long> {
    @Query("SELECT d FROM DemographicData d WHERE " +
           "(:minAge IS NULL OR d.age >= :minAge) AND " +
           "(:maxAge IS NULL OR d.age <= :maxAge) AND " +
           "(:country IS NULL OR d.country = :country) AND " +
           "(:startDate IS NULL OR d.date >= :startDate) AND " +
           "(:endDate IS NULL OR d.date <= :endDate)")
    List<DemographicData> filterData(
        @Param("minAge") Integer minAge,
        @Param("maxAge") Integer maxAge,
        @Param("country") String country,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
}

