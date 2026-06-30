package abstraction;

public class Abstract_main {

	public static void main(String[] args) {
		Sub as= new Sub();
		as.display();
		as.blackdog();
		AbstractDemo ab1= new Sub(); // add the sub class object to super class reference
		ab1.display();
		ab1.blackdog();
		new Sub();// it is an object of subclass anonimas object
		as.show();
		

	}

}
