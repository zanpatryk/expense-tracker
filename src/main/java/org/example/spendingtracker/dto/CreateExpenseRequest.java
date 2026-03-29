package org.example.spendingtracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.spendingtracker.model.ExpenseCategory;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateExpenseRequest {
    @Positive(message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotNull(message = "Category is required")
    private ExpenseCategory category;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    private List<String> tags;
}
