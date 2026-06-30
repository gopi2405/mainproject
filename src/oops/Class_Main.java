package oops;
import java.util.Scanner;
public class Class_Main {

	public static void main(String[] args) {
		Class cs= new Class(); //implemented class object
		Scanner sc = new Scanner(System.in);
		System.out.println("enter numbers:");
		int n = sc.nextInt();
		int m = sc.nextInt();
		cs.displayR(n,m);
		cs.displayS(n);
		cs.area(n,m);
		
		//cs.areaS();
		
		Rectangle r1 = new Class(); // assigning implemented object to  interface reference
		//r1.area();
		//r1.displayR();
		
		
		

	}

}
