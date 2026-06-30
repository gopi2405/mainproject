package myfirstproject;
import java.util.Scanner;
public class ArrayDemo {

	public static void main(String[] args) {
		int []a= new int[10];
		Scanner sc = new Scanner(System.in);
		int big=0;
		int temp=0;
		//a[i]=sc.nextInt();
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
			if(a[i]>big) {
				temp=big;
				big=a[i];
			}else if (a[i]>temp&&a[i]!=big) {
				temp=a[i];
			}
			System.out.println(temp);
			
			
		}
		
	}

}
