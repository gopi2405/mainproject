package pattrens;
import java.util.Scanner;
public class ArrPattren1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num= sc.nextInt();
		for(int i=1;i<=num;i++) {
			for(int k=1;k<num-2;k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(i);
			}
			System.out.println(" ");
		}
	}

}
