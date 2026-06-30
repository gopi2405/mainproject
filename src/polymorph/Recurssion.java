package polymorph;
import java.util.Scanner;
public class Recurssion {
	public int fact(int n) {
		if(n!=1) {
			n=n*fact(n-1);
		}else {
			return 1;
		}
		return n;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		Recurssion re= new Recurssion();
		System.out.println(re.fact(n));
	}
}
