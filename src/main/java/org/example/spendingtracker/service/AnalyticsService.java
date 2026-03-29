package org.example.spendingtracker.service;

import lombok.AllArgsConstructor;
import org.example.spendingtracker.dto.ExpenseCreatedEvent;
import org.example.spendingtracker.model.DailyAnalytics;
import org.example.spendingtracker.model.ExpenseCategory;
import org.example.spendingtracker.repository.AnalyticsRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

@Service
@AllArgsConstructor
public class AnalyticsService {
    private AnalyticsRepository analyticsRepository;

    public void updateAnalytics(ExpenseCreatedEvent expense){
        LocalDate expenseDate = LocalDate.ofInstant(expense.getTimestamp(), ZoneOffset.UTC);

        analyticsRepository.findByCategoryAndDate(expense.getExpenseCategory(), expenseDate)
                .map(existing -> {
                    existing.setTotalAmount(existing.getTotalAmount().add(expense.getAmount()));
                    return analyticsRepository.save(existing);
                })
                .orElseGet(() -> {
                    DailyAnalytics newAnalytics = DailyAnalytics.builder()
                            .category(expense.getExpenseCategory())
                            .date(expenseDate)
                            .totalAmount(expense.getAmount())
                            .build();

                    return analyticsRepository.save(newAnalytics);
                });
    }

    public BigDecimal getTotalSpentOnDate(LocalDate date) {
        List<DailyAnalytics> dailyRecords = analyticsRepository.findByDate(date);

        return dailyRecords.stream()
                .map(DailyAnalytics::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTotalForCategoryInDateRange(ExpenseCategory category, LocalDate startDate, LocalDate endDate) {
        List<DailyAnalytics> categoryRecords = analyticsRepository.findByCategoryAndDateBetween(category, startDate, endDate);

        return categoryRecords.stream()
                .map(DailyAnalytics::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<DailyAnalytics> getAllAnalytics(){
        return analyticsRepository.findAll();
    }
}
