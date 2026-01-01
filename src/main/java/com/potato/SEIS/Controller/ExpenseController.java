package com.potato.SEIS.Controller;

import com.potato.SEIS.DTO.ExpenseRequest;
import com.potato.SEIS.DTO.ExpenseResponse;
import com.potato.SEIS.Entity.Expense;
import com.potato.SEIS.Service.ExpenseService;
import com.potato.SEIS.Util.ExpenseMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
        Expense expense = ExpenseMapper.toEntity(requestDto);
        Expense savedExpense = expenseService.createExpense(expense, userId);

        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResponse>> getExpenseByUser(
            @PathVariable Long userId
    ) {
        List<Expense> expenseList = expenseService.getExpensesByUser(userId);

        List<ExpenseResponse> response = expenseList.stream()
                .map(ExpenseMapper::toDto)
                .toList();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
