package com.tnsif.oops.practice;
class department{
	public String showDepartmentInfo() {
		return "This is a college department.";
	}
}

class ComputerScience extends department{
	public String showLabDetails() {
		return "Computer department has 3 java labs.";
	}
}

public class Inheritance{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ComputerScience e=new ComputerScience();
		System.out.println(e.showDepartmentInfo());
		System.out.println(e.showLabDetails());
	}

}