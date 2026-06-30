package exceptionhandling;
import java.util.Scanner;
public class UserdefExceptionID {
	UserdefExceptionID(){
		System.out.println("user defind exception");
	}
	
	Scanner sc = new Scanner(System.in);
	public void checkExcep() {
		int id = 1234;
		int sid = sc.nextInt();
		if (id == sid) {
			System.out.println("correct user");
		}else {
			try {
			throw new NotCorrectIDException("not correct user");
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
	}
}
