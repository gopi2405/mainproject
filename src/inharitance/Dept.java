package inharitance;

public class Dept extends Employee {

	Dept(){
		empid=0;
		empsal=0;
	}
	
	void check() {
	
	if(empsal>50000) {
		System.out.println("Dept head and his Id: "+empid);
	}else {
		System.out.println("Normal employee and his id: "+empid);
	}
	
	}
}
