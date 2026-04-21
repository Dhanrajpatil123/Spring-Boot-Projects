package com.dhanraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.dhanraj.model.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{
	
	
	List<Expense> findByUserId(Long userId);

    @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE e.userId = :userId GROUP BY e.category")
    List<Object[]> findExpenseSummaryByCategory(Long userId);
    
    
    void deleteByUserId(Long userId);


}
