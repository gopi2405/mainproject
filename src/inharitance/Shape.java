package inharitance;

public class Shape {
	protected int len,bre;
	Shape()//non-parameterized constructor
	{
		len=100;
		bre=200;
		System.out.println("Statement from super class constructor");
	}
	Shape(int a, int b)//parameterized constructor
	{
		len=a;
		bre=b;
		System.out.println("parameterized super class constructor");
	}
	
	public void display() {
		System.out.println("the value of len:"+len);
		System.out.println("the value of bre:"+bre);
	}
}
