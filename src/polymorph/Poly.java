package polymorph;

public class Poly {
	private int len,bre;
	
	Poly(){
		len=10;
		bre=20;
		System.out.println("from Poly class constructor");
	}
	
	void display() {
		System.out.println("the value of len is"+len);
		System.out.println("the value of len is"+bre);
	}
	
	void area() {
		int res=len*bre;
		System.out.println("the area of rectangle: "+res);
	}
	int area(int side) {
		int res=side*side;
		return res;
		
	}
	void area(float f1) {
		float res= 3.14f*f1*f1;
		System.out.println("the area of circle: "+res);
	}
	float area(int height, float base) {
		float  res=0.5f * (height*base);
		return res;
		
	}
}
