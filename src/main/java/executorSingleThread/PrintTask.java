package executorSingleThread;

public class PrintTask implements Runnable {
    
    private final char targetChar; // Character to print

    // Constructor to initialize the character
    public PrintTask(char targetChar) {
        this.targetChar = targetChar;
    }

    @Override
    public void run() {
        // Print the character 1000 times
        for (int i = 1; i <= 100; i++) {
        	try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
            System.out.printf("%d%c",i,targetChar );
        }

        // Print which thread finished the task
        System.out.println("Print Task finished on thread: " + Thread.currentThread().getName());
    }
}
