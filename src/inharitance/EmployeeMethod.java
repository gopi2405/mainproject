package inharitance;

public class EmployeeMethod {
	private int empno;
	protected float basicsalary;
	EmployeeMethod(){
		empno=23;
		basicsalary = 12345.34f;
		System.out.println("statement from super constructor");
	}
	
	void calculateSalary()//over ridden method
	{
		System.out.println("the salary: "+basicsalary);
		System.out.println("the empno: "+empno);
	}

}
