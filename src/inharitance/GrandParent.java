package inharitance;

public class GrandParent {
	int a, b;
	GrandParent(){
		a=10;
		b=35;
		System.out.println("from GP class constructor");
	}
	void show() {
		System.out.println("a value is: "+a);
		System.out.println("b value is: "+b);
	}
}
