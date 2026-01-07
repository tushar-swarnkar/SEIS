package com.potato.SEIS.Repository;

import com.potato.SEIS.Entity.Expense;
import com.potato.SEIS.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);

    @Query(nativeQuery = true, value = "select * from expense e where e.id=:expenseId and e.user_id=:userId")
    Optional<Expense> findByIdAndUserId(Long expenseId, Long userId);
}
