package com.index;

public class Ternary_Operator {
	
	public static void main(String[] args) {
		int a=20, b=30;
		/*Syntax -->  (condition) ? true:false or if*/
		
		int max=(a>b)? a:b;
		System.out.println("Max is : "+max);

		
	/*Ternary with String*/
		int age=6;
		String result=(age>=18)? "Adult" : "Minor";
		
		System.out.println(result); // here we give input as int and get  output as String
		
	/*Nested Ternary Operator*/
		int score=95;
		String grade=(score>=90)? "A":
					 (score>=80)? "B":
					 (score>=70)? "C":
					 (score>=50)? "D" : "F";
		System.out.println("The Grade is : "+grade);
		
	/*Instance of Operator*/
		
		Ternary_Operator op1=new Ternary_Operator();
		Ternary_Operator op2=new Ternary_Operator();
		Ternary_Operator op3=new Ternary_Operator();
		
		//object instanceof classname
		System.out.println((op1 instanceof Ternary_Operator));
		System.out.println((op2 instanceof Ternary_Operator));
		System.out.println((op3 instanceof Ternary_Operator));
		
	}
}
