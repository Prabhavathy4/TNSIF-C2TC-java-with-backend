package com.tnsif.practice;

import java.util.Scanner;

public class GradeCalculation {
	public static void main(String args[]) {
	Scanner in=new Scanner(System.in);
	System.out.println("Enter your mark out of 100: ");
	int n=in.nextInt();
	if(n>=90 && n<=100) System.out.println("Grade A");
	else if(n>=75 && n<=89) System.out.println("Grade B");
	else if(n>=50 && n<=74) System.out.println("Grade C");
	else System.out.println("Fail");
	in.close();
}
}