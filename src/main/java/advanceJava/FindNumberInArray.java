package advanceJava;

import java.util.Scanner;

public class FindNumberInArray {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int myArr[] = { 10, 20, 30, 40, 50, 60, 70, 80 };
		System.out.println("Please enter a number");
		int number = s.nextInt();
		if (isNumber(myArr, number) == true) {
			System.out.println("Found");
		} else {
			System.out.println("Not found");
		}
		s.close();
	}

	public static boolean isNumber(int[] a, int num) {
		int index = 0;
		while (index < a.length) {
			if (a[index] == num) {
				return true;
			}
			index++;
		}
		return false;
	}

}
