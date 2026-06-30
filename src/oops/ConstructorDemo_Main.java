package oops;

public class ConstructorDemo_Main {

	public static void main(String[] args) {
		//ConstructorDemo c1 =new ConstructorDemo();//non-parameterised constructor call
		//c1.display();
		//c1.ConstructorDemo(12,25);//method
		
		ConstructorDemo c2 =new ConstructorDemo(25,49);//parameterised constructor call
		c2.display();
		ConstructorDemo de= new ConstructorDemo(c2);
		de = new ConstructorDemo(20,50);//reference variable of a constructor class
		de.display();
	}

}
