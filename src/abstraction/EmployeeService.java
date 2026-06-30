package abstraction;
interface Payment{
	public void pay();
}

class UPI implements Payment{

	@Override
	public void pay() {
		System.out.println("Payment done");		
	}
	
}
public class EmployeeService {

	public static void main(String[] args) {
	    Payment p = new UPI(); // Interface reference

        p.pay(); // Calling method

	}

}
