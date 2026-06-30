package inharitance;
import java.util.Scanner;
public class Dept_Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Dept dp =new Dept();
		dp.check();
		System.out.println("enter empid and empsal:");
		dp.empid=sc.nextInt();
		dp.empsal=sc.nextInt();
		dp.check();
	}

}
