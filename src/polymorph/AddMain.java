package polymorph;

public class AddMain {

	public static void main(String[] args) {
		ArthameticAdd ad = new ArthameticAdd();
		ad.add();
		ad.add(12.23f, 34);
		float res = ad.add(23, 24.5f);
		System.out.println(res);
		int res1= ad.add(12, 23, 43);
		System.out.println("additon of 3 numbers: "+res1);

	}

}
