package collectionFramework;

import java.util.HashMap;

public class Map {

	public static void main(String[] args) {
HashMap<String, Integer> m=new HashMap<String, Integer>();
m.put("p", 1);
m.put("s", 1);
m.put("d", 1);
m.put("e", 1);
m.put("f", 1);
m.put("g", 1);



System.out.println(m.size());
System.out.println(m.remove("p"));
System.out.println(m.containsKey("s"));
System.out.println(m.containsKey("k"));
System.out.println(m.remove("a"));

for (String key : m.keySet()) {
	System.out.println(key);
}


	}

}
