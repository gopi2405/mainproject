package myfirstproject;
import java.util.Scanner;
public class Fibnoq {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int fnum=0;
		int snum=1;
		int fib=0;
		int i=1;
		System.out.println("enter number:");
		int num=sc.nextInt();
		while(i<=num) {
			fib=snum+fnum;
			snum=fnum;
			System.out.println("fib numbers:"+fnum);
			fnum=fib;
			i++;
		}

		
	}

}
