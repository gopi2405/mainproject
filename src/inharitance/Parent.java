package inharitance;

public class Parent extends GrandParent {
	int c,d;
	Parent(){
		c=100;
		d=245;
		System.out.println("from P class constructor");
	}
	void display() {
		System.out.println("c value is: "+c);
		System.out.println("d value is: "+d);
	}
}
