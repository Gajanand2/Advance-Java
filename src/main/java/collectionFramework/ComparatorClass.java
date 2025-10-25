package collectionFramework;
//Not written properly just to understand concept

public class ComparatorClass {

	public int compare(String s, String t) {
		if (s.equals(t)) {
			return 0;
		} 
		else if (s.charAt(0)<t.charAt(0)) {
			return -1;
		}
		else {
			return 1;
		}
		
		
		
		
	}

}
