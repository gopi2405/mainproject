package string;

public class StringBufferdemp {
	public static void main(String[] args) {
		StringBuffer str1 = new StringBuffer("Education");//based on adding value size vary
		StringBuffer str2 = new StringBuffer("computer");
		System.out.println(str1.compareTo(str2));//it will return integer values if both are same will return '0'.
		System.out.println(str1.capacity());
		System.out.println(str1.length());
		str1.append("computer");
		System.out.println(str1.capacity());
		System.out.println(str1.length());
		str1.trimToSize();//changing the length of capacity according to length.
		System.out.println("capacity after trimming:"+str1.capacity());
		System.out.println("after trimming: "+str1.length());
		
		str1.setLength(18);
		System.out.println(str1);
		str1.trimToSize();
		System.out.println("capacity after trimming:"+str1.capacity());
		
		System.out.println(str1.substring(3, 10));
		System.out.println(str1.delete(2, 5));
		System.out.println(str1);
	}
}
