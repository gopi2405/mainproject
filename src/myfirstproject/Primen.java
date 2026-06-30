package myfirstproject;
import java.util.Scanner;
public class Primen {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number:");
		int num= sc.nextInt();
			if(num/2==1||num/3==1) {
				System.out.println("prime number:"+num);
			}else if(num%2==0||num%3==0) {
				System.out.println("not prime number:"+num);
			} else {
				System.out.println("prime number:"+num);
			}
		

	}

}
