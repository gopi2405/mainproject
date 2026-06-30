package exceptionhandling;
import java.util.Scanner;
public class NestedTryCatch {
	public void displayE() {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		try {
			int res = a/b;
			System.out.println("the res value "+res);
			try {
				int []ar = {1,2,3,4};
				ar[10]=100;
			}catch(ArithmeticException e) {
				System.out.println("From inner catch "+e);
			}
			finally {
				System.out.println("inner finally block excuted");
			}
			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("From outer catch");
		}
			
		finally {
			System.out.println("outer finally block excuted");
		}
		
		System.out.println("executed successfully");
	}
}
