package exceptionhandling;
import java.util.Scanner;
public class ExceptionDemo {
	public void sampleException() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter numbers:");
		int n1= sc.nextInt();
		int n2 = sc.nextInt();
		try {
		int res = n1/n2;
		System.out.println("result: "+res);
		}
		catch(Exception e) {
			//System.out.println(e);
			e.printStackTrace();//
		}
		System.out.println("after raising expception");
		sc.close();
	}
}
