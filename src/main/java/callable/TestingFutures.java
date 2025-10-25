package callable;

//import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestingFutures {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService service = Executors.newFixedThreadPool(3);
//service.submit(new Callable<Object>() {
//});
		
		FetchName f1=new FetchName("Gaju");
		FetchName f2=new FetchName("Jaju");
		FetchName f3=new FetchName("Laju");

		
		Future<String>name1=service.submit(f1);
		Future<String>name2=service.submit(f2);
		Future<String>name3=service.submit(f3);

		System.out.println(name1.get());
		System.out.println(name2.get());
		System.out.println(name3.get());

		service.shutdown();
	}
}