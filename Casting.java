package com.index;

public class Casting {

	public static void main(String[] args) {
		
		//Widening or automatic Type_casting
		int myint=8; //integer
		double mydouble=myint; //automatic or widening casting
		System.out.println("\nMy Integer : "+myint);
		System.out.println("\nMy double : "+mydouble);
		
		
		//Narrowing or manual Type_casting
		int myint1=9234567;
		byte byte1 =(byte) myint1;  //Narrowing or manual Type_casting
		System.out.println("\nMy int : "+myint1);
		System.out.println("\nMy byte : "+byte1);
	}

}
