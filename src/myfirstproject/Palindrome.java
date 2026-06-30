package myfirstproject;
import java.util.Scanner;
public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number:");
		int num= sc.nextInt();
		int num1 = num;
		int temp;
		int rev=0;
		for(int i=0;i!=num;) {
			temp =num%10;
			rev=rev*10+temp;
			num=num/10;
			System.out.println(rev);
			System.out.println(num);
			
			}
		
		if(num1==rev) {
			
			System.out.println("Palindrome number");
		}else {
			System.out.println("not palindrome number");			}
		}
	}

