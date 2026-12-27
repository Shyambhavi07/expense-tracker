package com.shyam.expense_tracker;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByOwnerUsername(String username);
    Optional<Expense> findByIdAndOwnerUsername(Long id, String username);
}