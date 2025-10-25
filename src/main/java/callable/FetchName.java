package callable;

import java.util.concurrent.Callable;

public class FetchName implements Callable<String> {
private final String name;
	
	
	public FetchName(String name) {
	super();
	this.name = name;
}


	@Override
	public String call() throws Exception {
		System.out.println("Getting from server"+name);
		Thread.sleep(4000);
		return name+"Indian";
	}

}
