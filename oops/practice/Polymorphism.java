package com.tnsif.oops.practice;

class Exam{
	public void evaluate() {
		System.out.println("Evaluating general exam...");
	}
}

class JavaExam extends Exam{
	public void evaluate() {
		System.out.println("Evaluating Java practical code...");
	}
}

public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaExam j=new JavaExam();
		j.evaluate();
	}

}
