package myfirstproject;
import java.io.IOException;
import java.util.Scanner;
public class CharExample {
	public static void main(String []args) throws IOException {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the character value");
		char ch = (char)(System.in.read());
		switch(ch){
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
			{
				System.out.println("Given Character is a Vowels");
				break;
			}
			default:
			{
				System.out.println("Given Character is a Consonent");
				break;
			}
			
		}
		
		sc.close();
	}

}
