package org.example.spendingtracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.spendingtracker.model.ExpenseCategory;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseCreatedEvent {
    @NotBlank
    private String id;

    @Positive(message = "Amount needs to be positive")
    private BigDecimal amount;

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotNull(message = "Category is required")
    private ExpenseCategory expenseCategory;

    @NotNull(message = "Timestamp is required")
    private Instant timestamp;

}