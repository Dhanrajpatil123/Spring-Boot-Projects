package com.dhanraj.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.Expense;
import com.dhanraj.repository.ExpenseRepository;

@Service
public class ExpenseServiceImpl implements ExpenseService{
	
	
	
	@Autowired
	private ExpenseRepository expenseRepository;
	
	

	@Override
	public Expense addExpense(Expense expense) {
		 
		expense.setCreatedAt(LocalDateTime.now());
		return expenseRepository.save(expense);
	}
	
	

	@Override
	public List<Expense> getExpensesByUserId(Long userId) {
		 
		return expenseRepository.findByUserId(userId);
	}

	
	
//	@Override
//	public void deleteExpense(Long userId) {
//		 
//		expenseRepository.deleteById(userId);
//		
//	}
//	
	
	@Override
	public void deleteExpense(Long id) {
	    expenseRepository.deleteById(id); // here id = expenseId
	}

	

	@Override
	public Map<String, Double> getSummaryByCategory(long userId) {
		 
		List<Object[]> summary = expenseRepository.findExpenseSummaryByCategory(userId);
        Map<String, Double> result = new HashMap<>();
        for (Object[] obj : summary) {
            result.put((String) obj[0], (Double) obj[1]);
        }
        return result;
        
	}

	
	
	
	
}
