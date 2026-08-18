package com.tnsif.oops.practice;

abstract class CollegeFee{
	abstract void payFee();
	public void receipt() {
		System.out.println("Receipt Generated!");
	}
}
class OnlinePayment extends CollegeFee{
	public void payFee() {
		System.out.println("Paid via UPI/NetBanking.");
	}
}

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OnlinePayment o=new OnlinePayment();
		o.receipt();
		o.payFee();
	}

}
