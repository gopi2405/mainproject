package exceptionhandling;
import java.util.Scanner;
public class MultiCatch {
	public void showE() {
	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	
	try {
		int res = a/b;
		int []ar = {1,2,3,4,2};
		ar[2] = 100;
		Integer i1 = null;
		int z=a*i1;
		
	}
	catch(ArrayIndexOutOfBoundsException e){
		System.out.println("array storage exceeded");
	}
	catch(ArithmeticException e){
		System.out.println("cannot be diveded by Zero");
	}
	catch(NullPointerException e) {
		System.out.println(e);
	}
	catch(Exception e) {
		System.out.println("program excuted");
	}
	
	}

}
