package oops;

public class ClassBuy implements FlowerShop, MeatShop {
	
	@Override
	public void buyF() {
		System.out.println("On the way I bought flowers");
	}
	
	public void buyM() {
		System.out.println("I bought meat");
	}

}
