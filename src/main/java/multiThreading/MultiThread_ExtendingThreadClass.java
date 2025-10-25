package multiThreading;

public class MultiThread_ExtendingThreadClass {

	public static void main(String[] args) {

		long startTime = System.currentTimeMillis();

		FirstTask t1 = new FirstTask();
		SecondTask t2 = new SecondTask();
		ThirdTask t3 = new ThirdTask();
		System.out.println("Starting first thread");
		
		t1.start();
		System.out.println("Starting second thread");

		t2.start();
		
		System.out.println("Starting second thread");

		t3.start();

		long endTime = System.currentTimeMillis();
		System.out.println(endTime - startTime);
	}

}
