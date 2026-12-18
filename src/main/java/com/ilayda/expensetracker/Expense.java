package com.ilayda.expensetracker;

import java.time.LocalDate;

public class Expense {
	private int id;
	private String title;
	private double amount;
	private Category category;
	private LocalDate date;
	private String note;

	public Expense(int id, String title, double amount, Category category, LocalDate date, String note) {
		this.id = id;
		this.title = title;
		this.amount = amount;
		this.category = category;
		this.date = date;
		this.note = note;
	}

	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;

	}

	@Override
	public String toString() {
		return "Expense [id=" + id + ", title=" + title + ", amount=" + amount + ", category=" + category + ", date="
				+ date + ", note=" + note + "]";
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

}
