package com.vcube.expensetracker.service;


import java.util.List;

import com.vcube.expensetracker.model.ExpenseTracker;

//interface tells what to do -declaration  (SRS -service or software requirement specification)
public interface ExpenseTrackerService {

	
	//create expense
	public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	
	//read the all expenses
	public abstract List<ExpenseTracker> getAllExpenses();
	
	//read expense by id
	public abstract ExpenseTracker getExpense(Long expenseId);
	
	//read the expense by category
	public abstract List<ExpenseTracker> getExpense(String category);
	
	//update expense
	public abstract ExpenseTracker updateExpense(ExpenseTracker expenseTracker,Long expenseId);
	
	//delete expense
	public abstract void deleteExpense(Long expenseId);
	
}
