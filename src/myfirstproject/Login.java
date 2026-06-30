package myfirstproject;
import java.util.Scanner;
public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter username and possword:");
		String username = sc.next();
		String pwd = sc.next();
		if(username.equals("gopi")&& pwd.equals("gopi12")){
		System.out.println("Login successful");
		}
		else{
		System.out.println("Login denied");
		}
		sc.close();
	}

}
