package Tasks;

public class sum_of_even_and_odd {
	public static void main(String[] args) {
		
		        int x = 102;

		        // Sum of even numbers up to 102
		        int nEven = x / 2;
		        int sumEven = nEven * (nEven + 1);

		        // Sum of odd numbers up to 101 (last odd before 102)
		        int nOdd = (x + 1) / 2;
		        int sumOdd = nOdd * nOdd;

		        System.out.println("Sum of Even numbers (1 to " + x + "): " + sumEven);
		        System.out.println("Sum of Odd numbers (1 to " + x + "): " + sumOdd);
	}
}
