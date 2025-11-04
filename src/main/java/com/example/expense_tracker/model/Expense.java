package com.example.expense_tracker.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document(collection = "expenses")
@Data


public class Expense {
    @Id
    private String id;
    private String userId; // owner
    private String title;
    private String description;
    private double amount;
    private Category category;
    private Instant createdAt;

}
