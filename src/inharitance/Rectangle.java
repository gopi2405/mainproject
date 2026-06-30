package inharitance;

public class Rectangle extends Shape {
	Rectangle() //sub class parameterized constructor
	{
		System.out.println("Statment from sub class constructor");
	}
	
	Rectangle(int l, int a) //sub class parameterized constructor
	{
		super(18,20);//calling super class parameterized constructor
		len=l;
		bre=a;
		System.out.println("Statment from sub class constructor");
	}
	
	void printValues()//it is used to find out which object created for both base and derived class.
	{
		System.out.println(this.hashCode());
		System.out.println(super.hashCode());
		System.out.println(this.getClass());
		System.out.println(super.getClass());
	}
	
	void area()
	{
		int res=len*bre;
		System.out.println("the res value:"+res);
	}
}
