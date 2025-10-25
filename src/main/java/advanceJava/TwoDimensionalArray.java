package advanceJava;

public class TwoDimensionalArray {
	public static void main(String[] args) {
		// Type 1
		int myArr[][] = new int[1][2];
		myArr[0][0] = 1;
		myArr[0][1] = 2;

		// Type 2
		int myArr1[][] = { { 1, 2, 3, 4 }, { 1, 2, 3, 4 }, { 1, 2, 3, 4 }, { 1, 5, 3, 4 } };
//    System.out.println(myArr1[3][1]);
		for (int i = 0; i < myArr1.length; i++) {
			for (int j = 0; j < myArr1[i].length; j++) {
				System.out.print(myArr1[i][j] + " ");
			}
			System.out.println();

		}

	}
}