package com.javaMultithreading;

public class BankTranscationSimulator {

	public static void main(String[] args) {
		Bank bank = new Bank();
		
		BankAccount acc1 = new BankAccount(1001,5000,1000);
		BankAccount acc2 = new BankAccount(1002,3000,500);
		
		bank.AddAccount(acc1);
		bank.AddAccount(acc2);
		
		Thread t1 = new Thread(new TranscationTask(bank),"Thread-1");
		Thread t2 = new Thread(new TranscationTask(bank),"Thread-2");
		Thread t3 = new Thread(new TranscationTask(bank),"Thread-3");
		
		t1.start();
		t2.start();
		t3.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
		}
		catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
		System.out.println("Final Balances: ");
		bank.printAllBalances();
		
		acc1.printTranscationHistory();
		acc2.printTranscationHistory();
	}

}
