package polymorph;

public class ArthameticAdd {
	private int num1,num2;
	ArthameticAdd(){
		num1=10;
		num2=20;
		System.out.println("from add class constructor");
	}
	
	void display() {
		System.out.println("the value of number1 is"+num1);
		System.out.println("the value of number2 is"+num2);
	}
	
	void add() {
		int res=num1+num2;
		System.out.println("addition of two numbers: "+res);
	}
	
	int add(int num1, int num2, int num3) {
		int res=num1+num2+num3;
		return res;
	}
	void add( float num2, int num) {
		float res= num+num2;
		System.out.println("addition of float and integar numbers: "+res);
	}
	float add(int num1,float num4) {
		float res=num1+num2;
		return res;
	}
}
