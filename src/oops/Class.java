package oops;

public class Class implements Rectangle, Square {

	@Override
	public void displayS(int len) {
		System.out.println("the value of side is "+ len);

	}

	//@Override
	//public void areaS() {
		//System.out.println("the result of square: "+side*side);
	//}


	public void displayR(int len, int bre) {
		System.out.println("the value of len: "+len);
		System.out.println("the value of bre: "+bre);

	}

	@Override
	public void area(int i, int j) {
		Rectangle.super.area(i,j);
		Square.super.area(i);

	}

}
