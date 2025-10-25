package multiThreading;

public class ThirdTask extends Thread {
@Override
public void run() {
	for (int i = 1; i < 1000; i++) {
		System.out.print("K ");
	}
	System.out.println("Third Task"+Thread.currentThread().getName());
	
	
}
}
