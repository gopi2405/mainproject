package collection;

import java.util.LinkedHashSet;

public class HashDemo {

	public static void main(String[] args) {
		LinkedHashSet<Integer> hs = new LinkedHashSet();
		
		for(int i=0;i<10;i++) {
			hs.add(i);
		}
		
		hs.add(-8);
		hs.add(5);
		
		System.out.println(hs);
		
	}

}
