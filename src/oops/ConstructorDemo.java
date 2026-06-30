package oops;

public class ConstructorDemo {
private int num1;//instance variable or non-static variables
private int num2;
private int n1;
private int n2;

private ConstructorDemo() //non-parameterised constructor
{
	n1=100;
	n2=200;
	System.out.println("Non parameterised constructor");
}
ConstructorDemo(int num1,int num2) //parameterised constructor
{
	this(); //calling private non-parameterised constructor
	this.num1=num1;
	this.num2=num2;
	System.out.println("parameterised constructor");
	
	}

ConstructorDemo(ConstructorDemo c1)//copy constructor
{
	num1=c1.num1;
	num1=c1.num1;
	System.out.println("copy constructor");
	
}

void ConstructorDemo(int a,int b) //once we add void it can be considered as method.
{
	num1=a;
	num2=b;
	System.out.println("the value of num1:"+num1);
	System.out.println("the value of num2:"+num2);
	
	}

void display() {
	this.add();
	System.out.println("the value of num1:"+num1);
	System.out.println("the value of num2:"+num2);
	System.out.println("the value of num1:"+n1);
	System.out.println("the value of num1:"+n2);
}

private void add() {
	int res=num1 +num2;
	System.out.println("the addition:"+res);
}

}
