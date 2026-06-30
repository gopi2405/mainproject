package exceptionhandling;

public class UserDefException {
	UserDefException(){
		System.out.println("user defind exception");
	}
	
	public void checkStatus() {
		int deposit = 10000;
		int  withdraw =20000;
		if(deposit>withdraw) {
			int balance = deposit*withdraw;
		}else {
			try {
				throw new InsufFunds("Funds are not available");
			}
			catch(Exception e) {
				System.err.println(e);
			}
		}
	}
}
