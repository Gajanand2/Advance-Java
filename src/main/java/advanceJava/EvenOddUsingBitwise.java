package advanceJava;

import java.util.Scanner;

public class EvenOddUsingBitwise {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int num = s.nextInt();
		if ((num & 1) == 1) {
			System.out.println("It is odd");
		} else {
			System.out.println("It is even");
		}
		s.close();
	}
	
}
