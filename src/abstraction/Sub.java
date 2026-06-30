package abstraction;

public class Sub extends AbstractDemo {
	
	Sub(){
		System.out.println("this is subclass constructor");
	}

	@Override
	void blackdog() {
		int res= num1+nm2;
		System.out.println("added value:"+res);
		
	}
	
	void show() {
		System.out.println("method from sub class");
	}

}
