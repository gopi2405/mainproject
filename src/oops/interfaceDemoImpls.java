package oops;

public class interfaceDemoImpls implements InterfaceDemo {
	interfaceDemoImpls(){
		System.out.println("this is Interface Impl class construuctor");
	}
	
	public void display() {
		System.out.println("the value if a is"+a);
		System.out.println("the value if b is"+b);
	}
	
	public void addition() {
		System.out.println("additon: "+a+b);
	}
}
