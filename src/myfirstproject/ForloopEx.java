package myfirstproject;
import java.util.Scanner;
public class ForloopEx {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rev = 0,temp;
		for(;n!=0;) {
			temp=n%10;
			rev = rev*10+temp;
			n=n/10;
		}
		System.out.println("the reverse value is"+rev);
		sc.close();
	}

}
