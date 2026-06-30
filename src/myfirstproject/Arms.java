package myfirstproject;
import java.util.Scanner;
public class Arms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int arms= sc.nextInt();
		int temp,rev;
		int sum=0;
		int result;
		while(arms>0) {
			temp = arms%10;
			rev = (temp*temp*temp);
			sum=sum+rev;
			if(arms/10!=0) {
				continue;
			}
			result=arms;
			if( result == sum) {
				System.out.println("arms:"+result);
			}
		}
	}

}
