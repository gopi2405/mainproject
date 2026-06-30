package oops;

public class EmployeeDemon {
	private int empId; //instance variables
	private String empName;
	private static String empDept; //Static variables
	
	static{
		System.out.println("Static block");
	}
	
	EmployeeDemon(){
		empId=1001;
		empName="gopi";
		System.out.println("Statements for non-parameterised constructor");
	}
	EmployeeDemon(int id, String name){
		empId=id;
		empName=name;
		System.out.println("Statements for parameterised constructor");
	}
	void display() {
		System.out.println("the emp Id:"+empId);
		System.out.println("the emp name:"+empName);
		System.out.println(empDept);
		empDept="h";
	}
	static void result() {
		//System.out.println("the emp Id:"+empId);
		//System.out.println("the emp name:"+empName);
		empDept="htmls";
		System.out.println(empDept);
		System.out.println("Statement from static method");
		
	}
	
}
