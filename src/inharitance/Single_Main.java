package inharitance;

public class Single_Main {

	public static void main(String[] args) {
		
		Rectangle r2 = new Rectangle();
		r2.area();
		r2.display();
		
		Rectangle r1 = new Rectangle(134,121); //sub class object creation
		r1.area(); // calling super class method
		r1.display(); //calling sub class method
		
		r1.printValues();
		r2.printValues();
	}

}
