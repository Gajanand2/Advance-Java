package collectionFramework;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClass {

	public static void main(String[] args) {
ArrayList<String> al=new ArrayList<String>();
	al.add("gyna6");
	al.add("gyna2");
	al.add("gyna3");
	al.add("gyna4");
	al.add("gyna5");
	Collections.sort(al);
Utility.print(al);
Collections.reverse(al);
Utility.print(al);

ArrayList<String> unmodifiable=(ArrayList<String>) Collections.unmodifiableCollection(al);	
unmodifiable.add("JK");//will throw exception because unmodifiableCollection.
		
	}

}
