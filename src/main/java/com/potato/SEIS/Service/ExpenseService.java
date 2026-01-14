package com.potato.SEIS.Service;

import com.potato.SEIS.DTO.ExpenseRequest;
import com.potato.SEIS.DTO.ExpenseResponse;
import com.potato.SEIS.Entity.Expense;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ExpenseService {

    ResponseEntity<Expense> createExpense(ExpenseRequest expense, Long userId);

    ResponseEntity<List<ExpenseResponse>> getExpensesByUser(Long userId);

    ResponseEntity<Expense> getExpenseById(Long expenseId, Long userId);

    ResponseEntity<ExpenseResponse> updateExpenseById(Long expenseId, ExpenseRequest expenseDto, Long userId);

    ResponseEntity<String> deleteExpenseById(Long expenseId, Long userId);

    ResponseEntity<List<ExpenseResponse>> getExpensesByMonth(int month, int year, Long userId);

    ResponseEntity<List<ExpenseResponse>> getExpensesByCategory(Long userId, String category);
}
