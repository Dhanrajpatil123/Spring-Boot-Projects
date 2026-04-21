package com.dhanraj.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "expenses")
public class Expense {
	
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long userId;

	    private String title;

	    private Double amount;

	    private String category;

	    private LocalDate expenseDate;

	    private LocalDateTime createdAt;
	    

		public Expense() {
			super();
			// TODO Auto-generated constructor stub
		}


		public Expense(Long id, Long userId, String title, Double amount, String category, LocalDate expenseDate,
				LocalDateTime createdAt) {
			super();
			this.id = id;
			this.userId = userId;
			this.title = title;
			this.amount = amount;
			this.category = category;
			this.expenseDate = expenseDate;
			this.createdAt = createdAt;
		}


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public Long getUserId() {
			return userId;
		}


		public void setUserId(Long userId) {
			this.userId = userId;
		}


		public String getTitle() {
			return title;
		}


		public void setTitle(String title) {
			this.title = title;
		}


		public Double getAmount() {
			return amount;
		}


		public void setAmount(Double amount) {
			this.amount = amount;
		}


		public String getCategory() {
			return category;
		}


		public void setCategory(String category) {
			this.category = category;
		}


		public LocalDate getExpenseDate() {
			return expenseDate;
		}


		public void setExpenseDate(LocalDate expenseDate) {
			this.expenseDate = expenseDate;
		}


		public LocalDateTime getCreatedAt() {
			return createdAt;
		}


		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
	    
	    
	    
	    
	    

}
