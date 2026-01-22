package com.javaMultithreading;

import java.util.Random;

public class TranscationTask implements Runnable{
	private Bank bank;
	private Random random = new Random();
	
	public TranscationTask(Bank bank) {
		this.bank = bank;
	}

	@Override
	public void run() {
		int acc1 = 1001;
		int acc2 = 1002;
		
		for(int i =0;i<5;i++) {
			int amount = random.nextInt(500)+100;
			bank.transfer(acc1, acc2, amount);
			
			try {
				Thread.sleep(500);
			}
			catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
	}
}
