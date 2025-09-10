package Tasks;
import java.util.*;
public class positive_negative_zero {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Your number please !! --> ");
		int num=sc.nextInt();
		if(num>0)
			System.out.println("You are a Positive one");
		else if(num==0)
			System.out.println("Bad Luck, Zero");
		else
			System.out.println("Clearly you are Negative !!");
		sc.close();
	}

}
