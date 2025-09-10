package Tasks;

public class frequency_of_letters {
	public static void main(String[] args) {
		
        String word = "APPLE";

        int countA = 0, countP = 0, countL = 0, countE = 0;

        char a = word.charAt(0);
        if (a == 'A') countA++;
        if (a == 'P') countP++;
        if (a == 'L') countL++;
        if (a == 'E') countE++;

        char b = word.charAt(1);
        if (b == 'A') countA++;
        if (b == 'P') countP++;
        if (b == 'L') countL++;
        if (b == 'E') countE++;

        char c = word.charAt(2);
        if (c == 'A') countA++;
        if (c == 'P') countP++;
        if (c == 'L') countL++;
        if (c == 'E') countE++;

        char d = word.charAt(3);
        if (d == 'A') countA++;
        if (d == 'P') countP++;
        if (d == 'L') countL++;
        if (d == 'E') countE++;

        char e = word.charAt(4);
        if (e == 'A') countA++;
        if (e == 'P') countP++;
        if (e == 'L') countL++;
        if (e == 'E') countE++;

        System.out.println("Frequency of A is --> " + countA);
        System.out.println("Frequency of P is --> " + countP);
        System.out.println("Frequency of L is --> " + countL);
        System.out.println("Frequency of E is --> " + countE);
    }

}
