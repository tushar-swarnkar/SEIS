package com.potato.SEIS.ServiceImpl;

import com.potato.SEIS.DTO.ExpenseRequest;
import com.potato.SEIS.DTO.ExpenseResponse;
import com.potato.SEIS.Entity.Expense;
import com.potato.SEIS.Entity.User;
import com.potato.SEIS.Repository.ExpenseRepository;
import com.potato.SEIS.Repository.UserRepository;
import com.potato.SEIS.Service.ExpenseService;
import com.potato.SEIS.Util.ExpenseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    public ResponseEntity<Expense> createExpense(ExpenseRequest requestDto) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            System.out.println("AUTHENTICATION NAME: " + authentication.getName());
            String email = authentication.getName();

            Optional<User> user = userRepository.findByEmail(email);
            if (user.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            Expense expense = ExpenseMapper.toEntity(requestDto);
            expense.setUser(user.get());

            Expense savedExpense = expenseRepository.save(expense);
            return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<List<ExpenseResponse>> getExpensesByUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            Optional<User> user = userRepository.findByEmail(email);

            if (user.isPresent()) {
                List<Expense> expenses = expenseRepository.findByUser(user.get());

                List<ExpenseResponse> responseList = expenses.stream()
                        .map(ExpenseMapper::toDto)
                        .toList();

                return new ResponseEntity<>(responseList, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<Expense> getExpenseById(Long expenseId, Long userId) {
        try {
            Optional<Expense> expense = expenseRepository.findById(expenseId);
            Optional<User> user = userRepository.findById(userId);

            if (user.isPresent() && expense.isPresent()) {
                return new ResponseEntity<>(expense.get(), HttpStatus.OK);
            } else if (!expense.get().getUser().getId().equals(userId)) {
                throw new RuntimeException("Unauthorized access to Expense");
            }

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<ExpenseResponse> updateExpenseById(Long expenseId, ExpenseRequest expenseDto) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            Optional<User> user = userRepository.findByEmail(email);
            if (!user.isEmpty()) {
                Long userId = user.get().getId();
                Optional<Expense> expense = expenseRepository.findByIdAndUserId(expenseId, userId);

                if (expense != null) {
                    expense.get().setTitle(expenseDto.getTitle());
                    expense.get().setAmount(expenseDto.getAmount());
                    expense.get().setCategory(expenseDto.getCategory());
                    expense.get().setExpenseDate(expenseDto.getExpenseDate());

                    expenseRepository.save(expense.get());

                    ExpenseResponse response = ExpenseMapper.toDto(expense.get());

                    return new ResponseEntity<>(response, HttpStatus.OK);
                }
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<String> deleteExpenseById(Long expenseId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            Optional<User> user = userRepository.findByEmail(email);
            if (user.isPresent()) {
                Long userId = user.get().getId();
                Optional<Expense> expense = expenseRepository.findByIdAndUserId(expenseId, userId);
                if (expense.isPresent()) {
                    expenseRepository.deleteById(expenseId);
                    return new ResponseEntity<>("Successfully deleted the Expense", HttpStatus.OK);
                }
                return new ResponseEntity<>("Expense with id:" + expenseId + " does not exist!", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<List<ExpenseResponse>> getExpensesByMonth(int month, int year) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            Optional<User> user = userRepository.findByEmail(email);
            if (user.isEmpty()) {
                return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
            }
            Long userId = user.get().getId();
            Optional<List<Expense>> expenseList = expenseRepository.findByMonth(userId, month, year);
            if (expenseList.isEmpty()) return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);

            List<ExpenseResponse> expenses = expenseList.get().stream()
                    .map(ExpenseMapper::toDto)
                    .toList();

            return new ResponseEntity<>(expenses, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<List<ExpenseResponse>> getExpensesByCategory(String category) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            Optional<User> user = userRepository.findByEmail(email);
            if (user.isEmpty()) return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);

            Long userId = user.get().getId();
            Optional<List<Expense>> expenseList = expenseRepository.findByCategory(userId, category);
            if (expenseList.isEmpty()) return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);

            List<ExpenseResponse> expenses = expenseList.get().stream()
                    .map(ExpenseMapper::toDto)
                    .toList();

            return new ResponseEntity<>(expenses, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }
}