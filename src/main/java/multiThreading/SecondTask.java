package multiThreading;

public class SecondTask extends Thread {
@Override
public void run() {
	for (int i = 1; i < 1000; i++) {
		System.out.print("I ");
	}
	System.out.println("Second Task"+Thread.currentThread().getName());
	
	
	
}
}
