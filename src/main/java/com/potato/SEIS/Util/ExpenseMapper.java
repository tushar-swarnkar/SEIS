package com.potato.SEIS.Util;

import com.potato.SEIS.DTO.ExpenseRequest;
import com.potato.SEIS.DTO.ExpenseResponse;
import com.potato.SEIS.Entity.Expense;

public class ExpenseMapper {

    public static Expense toEntity(ExpenseRequest dto) {
        Expense expense = new Expense();

        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory());
        expense.setExpenseDate(dto.getExpenseDate());

        return expense;
    }

    public static ExpenseResponse toDto(Expense expense) {
        ExpenseResponse dto = new ExpenseResponse();

        dto.setId(expense.getId());
        dto.setTitle(expense.getTitle());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setExpenseDate(expense.getExpenseDate());
        dto.setCreatedAt(expense.getCreatedAt());

        return dto;
    }
}
