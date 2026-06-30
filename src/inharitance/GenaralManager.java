package inharitance;

public class GenaralManager extends EmployeeMethod {
	private int perks;
	GenaralManager(){
		perks=1000;
	}
	@Override
	void calculateSalary()// overiding method
	{
		super.calculateSalary();
		System.out.println(perks+basicsalary);
	}
}
