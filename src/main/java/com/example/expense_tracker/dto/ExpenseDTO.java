package com.example.expense_tracker.dto;

import com.example.expense_tracker.model.Category;
import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
@Data

public class ExpenseDTO {
    private String id;
    @NotBlank
    private String title;
    private String description;
    @Min(0)
    private double amount;
    @NotNull
    private Category category;
    private Instant createdAt;
}
