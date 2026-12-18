package com.ilayda.expensetracker;

import java.time.LocalDate;

public class App {
	public static void main(String[] args) {
		Expense expense1 = new Expense(1, "magaza", 1000, Category.DIGER, LocalDate.of(2026, 12, 18), " ");
Expense expense2=new Expense(2,"market",2300,Category.YEMEK,LocalDate.of(2026,12,19),"12.19 market alısverisi");
		System.out.println(expense1);
		System.out.println(expense2);
	}
}
