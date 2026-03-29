package org.example.spendingtracker.service;

import org.example.spendingtracker.dto.ExpenseCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ExpenseEventService {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    private final RabbitTemplate rabbitTemplate;

    public ExpenseEventService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(ExpenseCreatedEvent expenseCreatedEvent){
        rabbitTemplate.convertAndSend(exchange, "", expenseCreatedEvent);
    }
}
