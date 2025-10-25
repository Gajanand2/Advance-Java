package functionalProgramming;

public class TestingLambda {

	public static void main(String[] args) {
		TestingLambda test = new TestingLambda();
		int sum = test.sum(6, 8);

		test.printString("Best");
		
		
//		toPrint->System.out.println(toPrint);
//        (a,b)->a+b;
//        (a,b)->{ 
//        	int sum = a+b;
//        System.out.println(sum);
//        }
//
	}

	public void printString(String toPrint) {
		System.out.println(toPrint);

	}

	public int sum(int a, int b) {
		int sum = a + b;
		return sum;

	}

}
