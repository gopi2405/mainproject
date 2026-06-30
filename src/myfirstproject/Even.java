package myfirstproject;
import java.util.Scanner;
public class Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int start = sc.nextInt();
		int end = sc.nextInt();
		while(start<end) {	
			start++;
			if(start %2 == 0) {
				
				System.out.println("Even numbers:"+start);
			}else {
				
				continue;
				
			}
			
			
			
		}
	}

}
