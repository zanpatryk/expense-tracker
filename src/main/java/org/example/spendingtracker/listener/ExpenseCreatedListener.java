package org.example.spendingtracker.listener;

import lombok.AllArgsConstructor;
import org.example.spendingtracker.dto.ExpenseCreatedEvent;
import org.example.spendingtracker.service.AnalyticsService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ExpenseCreatedListener {

    private final AnalyticsService analyticsService;

    @RabbitListener(queues = {"${rabbitmq.queue.create.expense.name}"})
    public void consume(ExpenseCreatedEvent expense){
        analyticsService.updateAnalytics(expense);
    }
}
