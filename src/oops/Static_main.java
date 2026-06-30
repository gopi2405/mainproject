package oops;

public class Static_main {

	public static void main(String[] args) {
		
		EmployeeDemon.result();
		EmployeeDemon ed1=new EmployeeDemon();
		ed1.display();
		EmployeeDemon ed2=new EmployeeDemon(12,"gopi1");
		ed2.display();
		//ed2.result();//The static method result() from the type EmployeeDemon should be accessed in a static way
	}

}
