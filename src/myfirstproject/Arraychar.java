package myfirstproject;
import java.util.Scanner;
public class Arraychar {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter size:");
	int n = sc.nextInt();
	char []ch=new char[n];
	 System.out.println("Enter characters:");
	for(int i=0;i<n;i++) {
		ch[i] =sc.next().charAt(0); 
	}
	for(char ch1:ch) {
		if(ch1=='A'||ch1=='E'||ch1=='I'||ch1=='O'||ch1=='U'||ch1=='a'||ch1=='e'||ch1=='i'||ch1=='o'||ch1=='u') {
			System.out.println("ovwel char:"+ch1);
		}else {
			System.out.println("not a ovwel char:"+ch1);
		}
		
	}
	}

}
