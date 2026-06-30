package oops;

public interface Rectangle {
	int len=12, bre=20;
	void displayR(int len, int bre);
	default void area(int len, int bre) {
		System.out.println("the result of rectangle: "+len*bre);
	}
	
}
