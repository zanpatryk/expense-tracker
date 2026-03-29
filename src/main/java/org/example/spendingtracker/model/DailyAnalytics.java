package org.example.spendingtracker.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "daily_analytics")
public class DailyAnalytics {
    @Id
    private String id;

    private LocalDate date;

    private ExpenseCategory category;

    private BigDecimal totalAmount;
}
