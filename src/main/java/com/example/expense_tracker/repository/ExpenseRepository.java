package com.example.expense_tracker.repository;

import com.example.expense_tracker.model.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.time.Instant;
import java.util.List;

public interface ExpenseRepository extends  MongoRepository<Expense,String> {
    List<Expense> findByUserIdOrderByCreatedAtDesc(String userId);
    List<Expense> findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(String userId, Instant start, Instant end);
}
