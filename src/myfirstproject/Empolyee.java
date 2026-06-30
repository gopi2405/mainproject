package myfirstproject;

public class Empolyee {
	int empid;
	String empname;
	String empadd;
	int empsal;
	public Empolyee(int empid,String empname, String empadd, int empsal) {
		this.empid = empid;
		this.empname = empname;
		this.empadd = empadd;
		this.empsal = empsal;
	}
	public Empolyee() {
		
	}
	public String toString() {
		return("empid=,"+empid+"empname=,"+empname+"empadd=,"+empadd+"empsal="+empsal);
	}
	
}
