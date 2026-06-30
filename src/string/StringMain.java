package string;

public class StringMain {

	public static void main(String[] args) {
		StringDemo sd = new StringDemo();
		char []str = {65,66,67,68,69};
		byte []b1 = {65,66,67,68,69};
		String str1 = new String(str);
		String str2 = new String(b1);
		System.out.println(str1);
		System.out.println(str2);
		System.out.println(str1.equals(str2));
		String str4 = "codegnan";
		
		byte []b2=str2.getBytes(); //convert the string in bytes
		
		char []str3 = str1.toCharArray(); // convert string into char.
		
		System.out.println(str1.charAt(0)); // show the value of index
		System.out.println(str1.indexOf('B')); // show index of value and if the value not available print output as "-1"
		System.out.println(str4.lastIndexOf('n')); // show last index.
		System.out.println(str1.lastIndexOf('n',2));
		System.out.println(str4.codePointAt(1));

		String st6 = String.valueOf(str); //  new way to object
		System.out.println(st6);
		String se1 = "codegnan iT Solution pvy lt";
		String []array = se1.split("");
		
		
		
		
	}

}
