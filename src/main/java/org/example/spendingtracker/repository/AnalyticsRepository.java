package org.example.spendingtracker.repository;

import org.example.spendingtracker.model.DailyAnalytics;
import org.example.spendingtracker.model.ExpenseCategory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AnalyticsRepository extends MongoRepository<DailyAnalytics, String> {
    Optional<DailyAnalytics> findByCategoryAndDate(ExpenseCategory category, LocalDate timestamp);

    List<DailyAnalytics> findByDate(LocalDate date);

    List<DailyAnalytics> findByCategoryAndDateBetween(ExpenseCategory category, LocalDate startDate, LocalDate endDate);

}
