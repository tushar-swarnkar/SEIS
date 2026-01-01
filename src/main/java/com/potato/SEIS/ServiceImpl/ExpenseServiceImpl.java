package com.potato.SEIS.ServiceImpl;

import com.potato.SEIS.Entity.Expense;
import com.potato.SEIS.Entity.User;
import com.potato.SEIS.Repository.ExpenseRepository;
import com.potato.SEIS.Repository.UserRepository;
import com.potato.SEIS.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    @Autowired
    public ExpenseServiceImpl(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Expense createExpense(Expense expense, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found!!"));

        expense.setUser(user);
        return expenseRepository.save(expense);
    }

    @Override
    public List<Expense> getExpensesByUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found!!"));

        return expenseRepository.findByUser(user);
    }

    @Override
    public Expense getExpenseById(Long expenseId, Long userId) {
        Expense expense = expenseRepository.findById(expenseId).orElseThrow(() -> new RuntimeException("Expense Not Found!!"));

        if (!expense.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized access to Expense");
        }

        return expense;
    }
}