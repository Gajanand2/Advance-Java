package multiThreading;

public class MultiThread_One {

	public static void main(String[] args) {
		
	System.out.println("Start Time"+System.currentTimeMillis());
		
		for (int i = 1; i < 1000; i++) {
			System.out.print("P ");
		}
		System.out.println("First Task");
		
		for (int i = 1; i < 1000; i++) {
			System.out.print("I ");
		}
		System.out.println("Second Task");
		
		for (int i = 1; i < 1000; i++) {
			System.out.print("K ");
		}
		System.out.println("Third Task");
		
		System.out.println("End Time"+System.currentTimeMillis());

	}

}
