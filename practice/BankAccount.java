package com.tnsif.practice;

public class BankAccount {
	private int balance;
	
	public void setBalance(int balance) {
		this.balance=balance;
	}
	
	public int getBalance() {
		return balance;
	}
	public static void main(String[] args) {
		BankAccount ba=new BankAccount();
		ba.setBalance(5000);
		System.out.println("Bank Balance: "+ba.getBalance());
		
	}
}
