package org.example.spendingtracker.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "expense")
public class Expense {
    @Id
    private String id;
    private BigDecimal amount;
    private String currency;
    private ExpenseCategory category;
    private String description;
    @CreatedDate
    private Instant timestamp;
    private List<String> tags;

}
