package myfirstproject;

public class WhileExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i =1;
		while(i<=20) {
			System.out.println("the value i is"+i);
			i++;
			if(i==10) {
				i++;
				continue;
			}
			
		}

	}

}
