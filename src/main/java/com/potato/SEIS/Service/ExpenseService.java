package com.potato.SEIS.Service;

import com.potato.SEIS.Entity.Expense;

import java.util.List;

public interface ExpenseService {

    Expense createExpense(Expense expense, Long userId);

    List<Expense> getExpensesByUser(Long userId);

    Expense getExpenseById(Long expenseId, Long userId);
}
