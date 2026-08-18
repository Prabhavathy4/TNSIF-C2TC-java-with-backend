package com.tnsif.practice;
import java.util.*;
public class UserGreeting {
	public static void main(String agrs[]) {
Scanner in=new Scanner(System.in);
String name=in.nextLine();
int age=in.nextInt();
System.out.println("Hello "+name+", you will be "+(age+1)+" years old next year!");
in.close();
}
}