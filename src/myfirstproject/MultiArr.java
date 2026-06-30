package myfirstproject;
import java.util.Scanner;
public class MultiArr {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int i,j;
		int [][]arr=new int[3][];
		arr[0]=new int[2];
		arr[1]=new int[1];
		arr[2]=new int[2];
		arr[0][0]=20;
		arr[0][1]=23;
		arr[1][0]=28;
		arr[2][0]=29;
		arr[2][1]=1;
		for(i=0;i<arr.length;i++) {
			for(j=0;j<arr[i].length;j++) {
				System.out.println(arr[i][j]);
			}
		}
		
	}
}
