package org.example.spendingtracker.service;

import lombok.RequiredArgsConstructor;
import org.example.spendingtracker.dto.CreateExpenseRequest;
import org.example.spendingtracker.dto.ExpenseCreatedEvent;
import org.example.spendingtracker.exception.ExpenseNotFoundException;
import org.example.spendingtracker.model.Expense;
import org.example.spendingtracker.repository.ExpenseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseEventService expenseEventService;

    //private static Logger LOGGER = LoggerFactory.getLogger(ExpenseService.class);

    public Expense createExpense(CreateExpenseRequest req){
        Expense expense = Expense.builder()
                .amount(req.getAmount())
                .currency(req.getCurrency())
                .category(req.getCategory())
                .description(req.getDescription())
                .tags(req.getTags())
                .build();

        Expense saved = expenseRepository.save(expense);

        ExpenseCreatedEvent expenseCreatedEvent = ExpenseCreatedEvent.builder()
                        .id(saved.getId())
                        .amount(saved.getAmount())
                        .currency(saved.getCurrency())
                        .expenseCategory(saved.getCategory())
                        .timestamp(saved.getTimestamp())
                        .build();

        expenseEventService.publish(expenseCreatedEvent);

        return  saved;
    }

    public Page<Expense> getAllExpenses(int page, int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("timestamp").descending());
        return expenseRepository.findAll(pageable);
    }

    public Expense getExpenseById(String id){
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with id: " + id));
    }

    public void deleteExpense(String id) {
        expenseRepository.deleteById(id);
    }
}
