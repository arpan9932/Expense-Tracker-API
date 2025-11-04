package com.example.expense_tracker.service;

import com.example.expense_tracker.dto.ExpenseDTO;
import com.example.expense_tracker.exception.ResourceNotFoundException;
import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.repository.ExpenseRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service


public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;
    public ExpenseDTO createExpense(String userId, ExpenseDTO dto) {
        Expense e = new Expense();
        BeanUtils.copyProperties(dto, e);
        e.setUserId(userId);
        e.setCreatedAt(Instant.now());
        Expense saved = expenseRepository.save(e);
        ExpenseDTO out = new ExpenseDTO();
        BeanUtils.copyProperties(saved, out);
        return out;
    }
    public List<ExpenseDTO> listExpenses(String userId) {
        return expenseRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<ExpenseDTO> listExpensesBetween(String userId, Instant start,
                                                Instant end) {
        return
                expenseRepository.findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(userId,
                                start, end)
                        .stream().map(this::toDto).collect(Collectors.toList());
    }
    public ExpenseDTO updateExpense(String userId, String expenseId, ExpenseDTO
            dto) {
        Expense e = expenseRepository.findById(expenseId).orElseThrow(() -> new
                ResourceNotFoundException("Expense not found"));
        if (!e.getUserId().equals(userId)) throw new
                ResourceNotFoundException("Expense not found for user");
        e.setTitle(dto.getTitle());
        e.setDescription(dto.getDescription());
        e.setAmount(dto.getAmount());
        e.setCategory(dto.getCategory());
        Expense saved = expenseRepository.save(e);
        return toDto(saved);
    }
    public void deleteExpense(String userId, String expenseId) {
        Expense e = expenseRepository.findById(expenseId).orElseThrow(() -> new
                ResourceNotFoundException("Expense not found"));
        if (!e.getUserId().equals(userId)) throw new
                ResourceNotFoundException("Expense not found for user");
        expenseRepository.delete(e);
    }
    private ExpenseDTO toDto(Expense e) {
        ExpenseDTO dto = new ExpenseDTO();
        BeanUtils.copyProperties(e, dto);
        return dto;
    }


}
