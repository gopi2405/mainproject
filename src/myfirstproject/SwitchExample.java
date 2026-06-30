package myfirstproject;
import java.util.Scanner;
public class SwitchExample {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the num value");
		int num = sc.nextInt();
		switch(num){
			case 1:
			{
				System.out.println("this is case one");
				break;
			}
			case 10:
			{
				System.out.println("this is case ten");
				break;
			}
			default:
			{
				System.out.println("this is default case");
				break;
			}
			case 15:
			{
				System.out.println("this is case 15");
				break;
			}
		}
		sc.close();
		
	}

}
