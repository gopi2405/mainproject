package myfirstproject;
import java.util.Scanner;
public class ArryProblems {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size:");
		int size=sc.nextInt();
		int []aa=new int[size];
		System.out.println("enter numbers:");
		for(int i=0;i<size;i++) {
			aa[i] = sc.nextInt();
		}
		for(int i=0;i<aa.length;i++) {
			System.out.println("array elements:"+aa[i]);
		}
		
		System.out.println("--------Reverse array-------");
		for(int i=aa.length-1;i>=0;i--) {
			System.out.println("array elements:"+aa[i]);
		}
		
		System.out.println("--------Sum of array elements-------");
		int sum=0;
		for(int i=0;i<aa.length;i++) {
			sum=sum+aa[i];
		}
		System.out.println("sum of array elements:"+sum);

		int avg = 0;
		System.out.println("--------Average of array elements-------");
		for(int i=0;i<aa.length;i++) {
			sum=sum+aa[i];
			avg=sum/aa.length;
		}
		System.out.println("avearge of array elements:"+avg);

	}
}
