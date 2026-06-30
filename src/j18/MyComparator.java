package j18;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MyComparator {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(56);
		al.add(34);
		al.add(90);
		al.add(2);
		System.out.println(al);
		
		Comparator<Integer> c = (i1,i2)->(i1<i2)?-1:(i1>i2)?1:0;
		Collections.sort(al,c);
		System.out.println(al);
	}

}
