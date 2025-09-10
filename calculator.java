package Tasks;
import java.util.*;
public class calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Num1 --> ");
		int n1=sc.nextInt();
		System.out.print("Num2 --> ");
		int n2=sc.nextInt();
		System.out.println("Which Operation (+, -, *, /, %) --> ");
		char c=sc.next().charAt(0);
		int add, sub, mul, mod;
		double div;
		
		switch(c) {
		case '+':
			add=n1+n2;
			System.out.println("Addition --> "+add);
			break;
		case '-':
			sub=n1-n2;
			System.out.println("Subtraction --> "+sub);
			break;
		case '*':
			mul=n1*n2;
			System.out.println("Multiplication --> "+mul);
			break;
		case '/':
			div=n1/n2;
			System.out.println("Division --> "+div);
			break;
		case '%':
			mod=n1%n2;
			System.out.println("Modulation --> "+mod);
			break;
			
		}
		
		
	}

}
