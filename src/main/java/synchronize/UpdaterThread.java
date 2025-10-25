package synchronize;

public class UpdaterThread extends Thread {
private final Counter c;

public UpdaterThread(Counter c) {
	this.c = c;
}

@Override
	public void run() {
for (int i = 0; i < 1000; i++) {
	c.increment();
}	

}


}
