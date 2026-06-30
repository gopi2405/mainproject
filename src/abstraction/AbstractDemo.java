package abstraction;

public abstract class AbstractDemo {
	protected int num1;
	protected int nm2;
	
	AbstractDemo()//absract class constractor
	{
		num1 =100;
		nm2 =234;
		System.out.println("statement from abstact class constructor");
	}
	
	void display() //concrete method
	{
		System.out.println("the value of num1: "+num1);
		System.out.println("the value of num2: "+nm2);
	}
	
	abstract void blackdog(); //abstract method
}
