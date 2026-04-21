package com.dhanraj.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.model.Expense;
import com.dhanraj.service.ExpenseService;

@RestController
@RequestMapping("/expense")
@CrossOrigin(origins = "http://localhost:5173")
public class ExpenseController {

	
	@Autowired
	private ExpenseService expenseService;
	
	
	
	// http://localhost:8080/expense/add
	
	@PostMapping("/add")
	public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {
		
		return new ResponseEntity<>(expenseService.addExpense(expense), HttpStatus.CREATED);
	}
	
	
	
	
	// http://localhost:8080/expense/1
	
	@GetMapping("/{userId}")
	public ResponseEntity<List<Expense>> getExpensesByUserId(@PathVariable Long userId){
		
		List<Expense> expenses = expenseService.getExpensesByUserId(userId);
		
		if (expenses.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		
		return new ResponseEntity<>(expenses, HttpStatus.OK);
		
	}
	
	
	
	// 
	
//	@DeleteMapping("/userId")
//	public ResponseEntity<?> deleteExpenses(@PathVariable Long userId){
//		
////		expenseService.deleteBy(userId);
//		
//		return ResponseEntity.noContent().build();   // return 204 no content
//	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
	    expenseService.deleteExpense(id);
	    return ResponseEntity.noContent().build();
	}

	
	
	
	
	@GetMapping("/summary/{userId}")
	public ResponseEntity<Map<String, Double>> getSummary(@PathVariable Long userId) {
	    Map<String, Double> summary = expenseService.getSummaryByCategory(userId);
	    return new ResponseEntity<>(summary, HttpStatus.OK);
	}

	
	
	
	
	
	
}
