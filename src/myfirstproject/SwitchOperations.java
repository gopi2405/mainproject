package myfirstproject;
import java.io.IOException;
import java.util.Scanner;
public class SwitchOperations {
	public static void main(String []args)throws IOException {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value:");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		char ch = (char)(System.in.read());
		switch(ch) {
		case '+':
		{
			System.out.println("addtion:" + (num1+num2));
			break;
		}
		case '-':
		{
			System.out.println("subtraction:" + (num1-num2));
			break;
		}
		case '*':
		{
			System.out.println("multiplication:" + (num1*num2));
			break;
		}
		case '/':
		{
			System.out.println("division:" + (num1/num2));
			break;
		}
		
		}
		sc.close();
	}
}
