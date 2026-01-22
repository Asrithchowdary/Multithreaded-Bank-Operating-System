package com.javaMultithreading;

import java.util.Date;

public class Transcation {
	private String type;
	private double amount;
	private Date date;
	
	public Transcation(String type, double amount) {
		this.type = type;
		this.amount = amount;
		this.date = new Date();
	}
	@Override
	public String toString() {
		return date +" |"+type+" |Amount: "+amount;
	}
}
