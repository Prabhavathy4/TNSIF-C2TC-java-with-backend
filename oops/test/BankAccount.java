package com.tnsif.oops.test;

	public class BankAccount {
		private String accountNumber;
		private double balance;
		// Constructor
		public BankAccount(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		}
		// Getters
		public String getAccountNumber() {
		return accountNumber;
		}
		public double getBalance() {
		return balance;
		}
		// Method to deposit money
		public void deposit(double amount) {
		balance += amount;
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b=new BankAccount("AC123", 5000.0);
		System.out.println("Account Number: "+b.getAccountNumber()+" have balance: "+b.getBalance());
	}
	}

