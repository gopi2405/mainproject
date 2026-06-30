package inharitance;

public class SuperP {
	int a,b;
	SuperP(){
		a=234;
		b=223;
		System.out.println("constructor of super class");
		display();
	}
	void display() {
		System.out.println("the value of a:"+a);
		System.out.println("the value of b:"+b);
	}
}
