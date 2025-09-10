package com.index;

public class Operators {

	public static void main(String[] args) {
		
		/* Arithmetic Operator*/
		
		{
				int a1=13, b1=4, result;
				// % Remainder
				result=a1%b1;
				System.out.println("% value is : "+result);
				
				
				// -/- Divide(Quotient)
				float result1=a1/b1;
				System.out.println("/ value is : "+result1);
				
				
				// * multiplication
				int result2=a1*b1;
				System.out.println("* value is : "+result2);
						
		
	}
		/*Unary Operator*/
		{
				
			int a2=13;
			//unary(+,-)
			int result_Unary=+5;
			System.out.println("% value is : "+result_Unary);
			
			
			
			// post-increment --> use the value then increase
			System.out.println("Post increment ++ "+a2++);
			System.out.println(a2);
			
			
			//pre- increment --> Increase first, then use
			System.out.println("Pre increment ++ "+ ++a2);
			System.out.println(a2);
			
			
			//post- decrement --> use the value then increase
			System.out.println("Post decrement-- "+a2--);
			System.out.println(a2);
			
			
			//pre- decrement --> use the value then increase\
			System.out.println("Pre decrement-- "+ --a2);
			System.out.println(a2);
		}
		
		/*comparison operator*/
		{
			int e=20,f=30,g=40;
			// > --Greater than
			System.out.println("\nWhich is Greater : "+(f>e));
			
			//< --Lesser than
			System.out.println("Which is Lesser : "+(f<e));

			//== --Equal or not
			System.out.println("Equal or not : "+(f==e));
			
			// >= --Greater than or Equal to
			System.out.println("Greater than or Equal to : "+(f>=e));
			
			// >= --Lesser than or Equal to
			System.out.println("Lesser than or Equal to : "+(f<=e));
			
			// != --Not Equal to
			System.out.println("Not Equal to : "+(f!=e));
			
		}
		
		/*Logical Operator*/
		{
			boolean x=true,y=false;
			
			// && --And operator
			System.out.println((x && y));
			
			// || --Or operator
			System.out.println((x || y));
			
			// ! --Not operator
			System.out.println((!x));
		}
		
	}

}
