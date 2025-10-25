package collectionFramework;

import java.util.Collection;

public class Utility {
public static <E> void print(Collection<E> c) {
	for (Object col : c) {
		System.out.println(col);
	}
	
}
}
