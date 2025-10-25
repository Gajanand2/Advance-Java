package synchronize;

public class TestingSynchronize {
	public static void main(String[] args) {
		Counter c = new Counter();

		UpdaterThread t1 = new UpdaterThread(c);
		UpdaterThread t2 = new UpdaterThread(c);

		t1.start();
		t2.start();

		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Final count : " + c.getCount());
	}
}
