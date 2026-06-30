package exceptionhandling;

public class UserdefindMain {

	public static void main(String[] args) throws InsufFunds {
		UserDefException ud = new UserDefException();
		ud.checkStatus();
	}

}
