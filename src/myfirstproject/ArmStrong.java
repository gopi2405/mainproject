package myfirstproject;
import java.util.Scanner;
public class ArmStrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int st = sc.nextInt();
		int end = sc.nextInt();
		int result =0,temp,sum;
		for(;st<=end;) {
			result = st;
			sum=0;
			for(;st!=0;) {
				temp = st%10;
				sum=sum+(temp*temp*temp);
				st= st/10;
			}
			st=result;
			if(sum== result) {
				System.out.println("ArmStrong="+result);
			}
			st++;
		}

		}

}
