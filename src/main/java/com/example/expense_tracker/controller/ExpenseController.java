package com.example.expense_tracker.controller;

import com.example.expense_tracker.dto.ExpenseDTO;
import com.example.expense_tracker.service.ExpenseService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
@RestController
@RequestMapping("/api/expenses")

public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;
    // helper to get current username (subject) from Authentication
    private String currentUsername(Authentication auth) {
        return auth.getName();
    }
    @PostMapping
    public ResponseEntity<ExpenseDTO> createExpense(Authentication auth, @Valid
    @RequestBody ExpenseDTO dto) {
        ExpenseDTO out = expenseService.createExpense(currentUsername(auth),
                dto);
        return ResponseEntity.ok(out);
    }
    @GetMapping
    public ResponseEntity<List<ExpenseDTO>> listExpenses(Authentication auth,
                                                         @RequestParam(value =
                                                                 "filter", required = false) String filter,
                                                         @RequestParam(value =
                                                                 "start", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                                         Instant start,
                                                         @RequestParam(value =
                                                                 "end", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                                             Instant end) {
        String userId = currentUsername(auth);
        if (filter == null) {
            return ResponseEntity.ok(expenseService.listExpenses(userId));
        }
        Instant now = Instant.now();
        switch (filter.toLowerCase()) {
            case "past_week":
                return
                        ResponseEntity.ok(expenseService.listExpensesBetween(userId, now.minus(7,
                                ChronoUnit.DAYS), now));
            case "past_month":
                return
                        ResponseEntity.ok(expenseService.listExpensesBetween(userId, now.minus(1,
                                ChronoUnit.MONTHS), now));
            case "last_3_months":
                return
                        ResponseEntity.ok(expenseService.listExpensesBetween(userId, now.minus(3,
                                ChronoUnit.MONTHS), now));
            case "custom":
                if (start == null || end == null) return
                        ResponseEntity.badRequest().build();
                return
                        ResponseEntity.ok(expenseService.listExpensesBetween(userId, start, end));
            default:
                return ResponseEntity.badRequest().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDTO> updateExpense(Authentication auth,
                                                    @PathVariable("id") String id, @Valid @RequestBody ExpenseDTO dto) {
        ExpenseDTO updated =
                expenseService.updateExpense(currentUsername(auth), id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpense(Authentication auth,
                                           @PathVariable("id") String id) {
        expenseService.deleteExpense(currentUsername(auth), id);
        return ResponseEntity.noContent().build();
    }
    }
