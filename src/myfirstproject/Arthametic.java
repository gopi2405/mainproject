package myfirstproject;
import java.util.Scanner;
import java.io.IOException;
public class Arthametic {

	public static void main(String[] args)throws IOException{
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value:");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		System.out.println("enter oparation to perform");
		char ch = (char)(System.in.read());
		do {
			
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
		System.out.println("perform another operation");
		 ch = (char)(System.in.read());
		}
		while(ch == 'Y'||ch =='y');
	
	}

}
