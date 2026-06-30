package oops;

public interface Square {
	int len =23;
	void displayS(int len);
	
	default void area(int len) {
		System.out.println("the result of square: "+len*len);
	}
}
