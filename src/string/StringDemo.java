package string;

public class StringDemo {

	String str1 = "mike";
	String st2 = new String("mike");
	
	void compare() {
		if(str1.equals(st2)) //checks the content
		{
			System.out.println("both are equals");
		}else if(str1 == st2) //checks the reference
		{
			System.out.println("both are not equal");
		}
	}
		

	}

