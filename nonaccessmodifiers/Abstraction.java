package com.tnsif.nonaccessmodifiers;


abstract class Abstraction{
	
	abstract void draw(); //functionality or declaration

}

class Square extends Abstraction{
	
	void draw() {
		System.out.println("Drawing a square");
	}
	
}

public class Abstraction {

	public static void main(String[] args) {
		
		Square s = new Square();
		s.draw();
		
		
		

	}

}
