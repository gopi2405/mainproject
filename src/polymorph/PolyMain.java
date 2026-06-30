package polymorph;

public class PolyMain {

	public static void main(String[] args) {
		Poly p1= new Poly();
		p1.area();
		int res=p1.area(100);
		System.out.println(res);
		p1.area(12.09f);
		float res1=p1.area(12, 10.87f);
		System.out.println(res1);
		

	}

}
