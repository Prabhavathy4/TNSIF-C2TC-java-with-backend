package com.tnsif.oops.practice;

public class Encapsulation {
	private String name;
	private int mark;
	
	public String setName(String name) {
		return this.name=name;
	}
	public String getName() {
		return name;
	}
	
	public int setMark(int mark) {
		return this.mark=mark;
	}
	public int getMark() {
		return mark;
	}
	
	public void grade() {
		if(mark>=0 && mark<=100) System.out.println(name+" : "+mark);
		else System.out.println("Invalid mark");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encapsulation e=new Encapsulation();
		e.setName("Santhu");
		e.setMark(99);
		e.grade();
		e.setName("Prabha");
		e.setMark(990);
		e.grade();
	}

}
