package com.index;

import java.util.*;
public class Decision_making {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
	/* if else (Conditional Statement) */
		
		System.out.print("First number : ");
		int a=sc.nextInt();
		System.out.print("Second number : ");
		int b=sc.nextInt();
		System.out.print("Third number : ");
		int c=sc.nextInt();
		
		int total=a+b+c;
		System.out.println("\nThe total number is -->"+total);
		
		if(total<100)
			System.out.println("\nTotal is LOW");
		else
			System.out.println("\nWOW, The total is high !!");
		
		/* task-- want to print all else if conditions */
	/* if else Ladder (else-if else)  */
		
		if(total<100)
			System.out.println("Total is too LOW !!");
		else if(total>10)
			System.out.println("WOW, now More than 10");
		else if(total>20)
			System.out.println("WOW, now More than 20");
		else if(total>30)
			System.out.println("WOW, now More than 30");
		else if(total>40)
			System.out.println("WOW, now More than 40");
		else if(total>50)
			System.out.println("WOW, now More than 50");
		else if(total>60)
			System.out.println("WOW, now More than 60");
		else if(total>70)
			System.out.println("WOW, now More than 70");
		else if(total>80)
			System.out.println("WOW, now More than 80");
		else if(total>90)
			System.out.println("WOW, now More than 90");
		
		sc.close();
	}

}
