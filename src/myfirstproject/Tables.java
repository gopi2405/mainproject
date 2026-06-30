package myfirstproject;
import java.util.Scanner;
public class Tables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number:");
		int num1 = sc.nextInt();
		for(int i =1; i<=10; i++) {
			System.out.println("table:"+ num1*i);
		}
	}

}
