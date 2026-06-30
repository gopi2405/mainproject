package collection;
import java.util.HashMap;
public class Demo6 {

	public static void main(String[] args) {
		HashMap hm = new HashMap<>();
		
		hm.put(123, "satya");
		hm.put(125, "satya");
		hm.put(126, "sata");
		hm.put(128, "sa");
		
		hm.put( "satya",456);
		hm.put( "",456);
		
		
		System.out.println(hm);
		System.out.println(hm.containsKey(125));
		System.out.println(hm.get(125));
		System.out.println(hm.getOrDefault(129, "no value"));
		

	}

}
