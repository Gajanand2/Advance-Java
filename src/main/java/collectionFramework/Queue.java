package collectionFramework;

import java.util.LinkedList;

public class Queue {

	public static void main(String[] args) {
		LinkedList<String> q = new LinkedList<String>();
		q.add("Gaju");
		q.offer("Patil");
		System.out.println(q.peek());
		System.out.println(q.element());
		System.out.println(q.poll());

		Utility.print(q);

	}

}
