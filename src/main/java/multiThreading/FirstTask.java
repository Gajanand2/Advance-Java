package multiThreading;

public class FirstTask extends Thread {
@Override
public void run() {
	for (int i = 1; i < 1000; i++) {
		System.out.print("P ");
	}
	System.out.println("First Task"+Thread.currentThread().getName());
	
	
}
}
