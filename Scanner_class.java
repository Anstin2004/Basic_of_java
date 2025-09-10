package com.index;

import java.util.*;

public class Scanner_class {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your Salary --> ");
		double salary=sc.nextDouble();
		System.out.println("the salary is "+salary);
		
		sc.nextLine();
		System.out.println("Enter the name --> ");
		String name=sc.nextLine();
		System.out.println("the Name is "+name);
		
		System.out.println("Enter the Character");
		char ch=sc.next().charAt(0);
		System.out.println("character is "+ch);
		
		sc.close();
	}
}
