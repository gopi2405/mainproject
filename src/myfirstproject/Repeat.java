package myfirstproject;
import java.util.Scanner;
public class Repeat {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size:");
		int n = sc.nextInt();
		System.out.println("Enter numbers:");
		int []num = new int[n];
		for(int i=0;i<n;i++) {
		num[i]=sc.nextInt();
		}
		System.out.println("Enter search number:");
		int num1 = sc.nextInt();
		int temp=0;
		for(int i=0;i<n;i++) {
			
			if(num[i]== num1) {
				temp++;
				System.out.println("repeats"+temp);
				
			}else {
				System.out.println("");
			}
		}

	}

}
