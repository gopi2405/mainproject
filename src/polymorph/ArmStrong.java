package polymorph;
import java.util.Scanner;
public class ArmStrong {
	public int astrong(int n) {
		int sum=0;
		if(n!=0) {
		int temp= n%10;
		sum=sum+temp*temp*temp;
	    astrong(n/10);
		}else {
			return 1;
		}

		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		ArmStrong as= new ArmStrong();
		int arm= as.astrong(n);
		System.out.println(n);
		if(arm==n) {
			System.out.println("ArmStrong no");
		}else {
			System.out.println("not a ArmStrong no");
		}
	}

}
