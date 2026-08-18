package com.tnsif.practice;

import java.util.Scanner;

public class OddEven {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=in.nextInt();
		System.out.println(n%2==0 ? "Even" : "Odd");
		in.close();
	}

}
