package com.dhanraj.service;

import java.util.List;
import java.util.Map;

import com.dhanraj.model.Expense;

public interface ExpenseService {

	
	Expense addExpense(Expense expense);
	
	List<Expense> getExpensesByUserId(Long userId);
	
	void deleteExpense(Long userId);
	
	Map<String, Double> getSummaryByCategory(long userId);
	
	
	
}
