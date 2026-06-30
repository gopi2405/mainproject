package myfirstproject;
import java.util.Scanner;
public class Sequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int i=5;
		for(i=0;i<num;i++) {
			for(int j=5;j>=i;j--) {
				
				System.out.print(j);
		
			}
			System.out.println();
			if(i==0) {
				break;
			}
			}
			
	}

}
