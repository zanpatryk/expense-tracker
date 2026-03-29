package org.example.spendingtracker.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.spendingtracker.dto.CreateExpenseRequest;
import org.example.spendingtracker.model.DailyAnalytics;
import org.example.spendingtracker.model.Expense;
import org.example.spendingtracker.model.ExpenseCategory;
import org.example.spendingtracker.service.AnalyticsService;
import org.example.spendingtracker.service.ExpenseService;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@AllArgsConstructor
public class ExpenseController {

    private ExpenseService expenseService;
    private AnalyticsService analyticsService;

    @PostMapping
    public Expense createExpense(@RequestBody @Valid CreateExpenseRequest req){
        return expenseService.createExpense(req);
    }

    @GetMapping
    public Page<Expense> getAllExpenses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return expenseService.getAllExpenses(page, size);
    }

    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable String id){
        return expenseService.getExpenseById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        expenseService.deleteExpense(id);
    }

    @GetMapping("/analytics")
    public List<DailyAnalytics> getAnalytics() {
        return analyticsService.getAllAnalytics();
    }

    @GetMapping("/analytics/daily")
    public Map<String, Object> getDailyTotal(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        BigDecimal total = analyticsService.getTotalSpentOnDate(date);

        Map<String, Object> response = new HashMap<>();
        response.put("date", date);
        response.put("totalSpent", total);
        return response;
    }

    @GetMapping("/analytics/category")
    public Map<String, Object> getCategoryTotalInRange(
            @RequestParam ExpenseCategory category,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        BigDecimal total = analyticsService.getTotalForCategoryInDateRange(category, startDate, endDate);

        Map<String, Object> response = new HashMap<>();
        response.put("category", category);
        response.put("startDate", startDate);
        response.put("endDate", endDate);
        response.put("totalSpent", total);
        return response;
    }
}
