package com.potato.SEIS.Controller;

import com.potato.SEIS.DTO.ExpenseRequest;
import com.potato.SEIS.DTO.ExpenseResponse;
import com.potato.SEIS.Entity.Expense;
import com.potato.SEIS.Service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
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

    @PostMapping
    public ResponseEntity<Expense> createExpense(
            @Valid @RequestBody ExpenseRequest requestDto
    ) {
        return expenseService.createExpense(requestDto);
    }

    @GetMapping("/expense-list")
    public ResponseEntity<List<ExpenseResponse>> getExpenseByUser() {
        return expenseService.getExpensesByUser();
    }

    @PutMapping("/{expenseId}")
    public ResponseEntity<ExpenseResponse> updateExpenseById(
            @PathVariable("expenseId") Long expenseId,
            @Valid @RequestBody ExpenseRequest requestDto
    ) {
        return expenseService.updateExpenseById(expenseId, requestDto);
    }

    @DeleteMapping("/{expenseId}")
    public ResponseEntity<String> deleteExpenseById(@PathVariable Long expenseId) {
        return expenseService.deleteExpenseById(expenseId);
    }

    @GetMapping("/summary/monthly")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByMonth(
            @RequestParam int month,
            @RequestParam int year
    ) {
        return expenseService.getExpensesByMonth(month, year);
    }

    @GetMapping("/category")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByCategory(@RequestParam String category) {
        return expenseService.getExpensesByCategory(category);
    }
}
