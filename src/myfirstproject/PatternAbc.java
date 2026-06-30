package myfirstproject;
import java.util.Scanner;
public class PatternAbc {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 65;
		for(int i=0;i<=5;i++) {
			for(int j=n; j<=69-i;j++) {
				System.out.print((char)j);
			}
			System.out.println();
		}
	}
}
