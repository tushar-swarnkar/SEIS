package com.potato.SEIS.Controller;

import com.potato.SEIS.DTO.ExpenseRequest;
import com.potato.SEIS.DTO.ExpenseResponse;
import com.potato.SEIS.Entity.Expense;
import com.potato.SEIS.Service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    @Autowired
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<Expense> createExpense(
            @PathVariable Long userId,
            @Valid @RequestBody ExpenseRequest requestDto
    ) {
        return expenseService.createExpense(requestDto, userId);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResponse>> getExpenseByUser(@PathVariable Long userId) {
        return expenseService.getExpensesByUser(userId);
    }

    @PutMapping("/{expenseId}/user/{userId}")
    public ResponseEntity<ExpenseResponse> updateExpenseById(
            @PathVariable("expenseId") Long expenseId,
            @PathVariable("userId") Long userId,
            @Valid @RequestBody ExpenseRequest requestDto
    ) {
        return expenseService.updateExpenseById(expenseId, requestDto, userId);
    }

    @DeleteMapping("/{expenseId}/user/{userId}")
    public ResponseEntity<String> deleteExpenseById(
            @PathVariable Long expenseId,
            @PathVariable Long userId
    ) {
        return expenseService.deleteExpenseById(expenseId, userId);
    }

    @GetMapping("/summary/monthly")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByMonth(
            @RequestParam int month,
            @RequestParam int year,
            @RequestParam Long userId
    ) {
        return expenseService.getExpensesByMonth(month, year, userId);
    }

    @GetMapping("/category")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByCategory(
            @RequestParam Long userId,
            @RequestParam String category
    ) {
        return expenseService.getExpensesByCategory(userId, category);
    }
}
