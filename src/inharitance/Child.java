package inharitance;

public class Child extends Parent {
	int e,f;
	Child(){
		e=90;
		f=78;
		System.out.println("from sub class constructor");
	}
	
	void dispay() {
		System.out.println("e value is: "+e);
		System.out.println("f value is: "+f);
		
	}
	void sum() {
		int res=a+b+c+d+e+f;
		System.out.println("result:"+res);
	}
}
