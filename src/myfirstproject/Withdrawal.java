package myfirstproject;
import java.util.Scanner;
public class Withdrawal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int balence = 10000;
		System.out.println("enter withdrawal amount:");
		int withdrawal = sc.nextInt();
		if(withdrawal<=balence) {
			System.out.println("withdraw successful:"+withdrawal);	
		}else {
			System.out.println("insufficent funds");
		}
		sc.close();
	}

}
