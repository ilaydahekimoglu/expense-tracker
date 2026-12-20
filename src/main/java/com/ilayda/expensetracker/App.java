package com.ilayda.expensetracker;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDate;

public class App {
	public static void main(String[] args) {
		List<Expense> liste = new ArrayList<>();
		Expense expense1 = new Expense(1, "shopping center", 1000, Category.OTHER, LocalDate.of(2026, 12, 18), "");
		Expense expense2 = new Expense(2, "market", 2300, Category.FOOD, LocalDate.of(2026, 12, 19),
				"12.19 market alısverisi");
		Expense expense3 = new Expense(3, "incorrect", -100, Category.OTHER, LocalDate.of(2026, 12, 20), "");

		System.out.println(expense1);
		System.out.println(expense2);
		System.out.println(expense3);
		liste.add(expense1);
		liste.add(expense2);
		liste.add(expense3);

		for (Expense e : liste) {
			try {

				invalidAmount(e);
			}

			catch (InvalidAmountException ex) {
				System.out.println(ex.getMessage());
			}
		}
       try {
    	   Expense e1=expenseFind(liste,1);
    	   System.out.println(e1);
    	   Expense e2=expenseFind(liste,2);
    	   System.out.println(e2);
    	   Expense e3=expenseFind(liste,4);
    	   System.out.println(e3);
       }
       catch(ExpenseNotFoundException ex) {
    	   System.out.println(ex.getMessage());
       }
		
		
	}

	public static void invalidAmount(Expense expense1) throws InvalidAmountException {
		if (expense1.getAmount() <= 0)
			throw new InvalidAmountException("The amount must be greater than 0.");
	}

	public static Expense expenseFind(List<Expense> liste, int id) throws ExpenseNotFoundException {
		for (Expense e : liste) {
			if (e.getId() == id)
				return e;
		}
		throw new ExpenseNotFoundException("Expense not found with id: " + id);
	}

}
