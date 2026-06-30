package exceptionhandling;

public class ByteDemo {

	public static void main(String[] args) {
		byte b1 = 10;
		byte b2 = 20;
		
		Byte obj1 = 10; // auto boxing
		Byte obj2 = new Byte(b1);
		if(b1==obj1) {
			System.out.println("Equal");
		}else {
			System.out.println("not Equal");
		}
		System.out.println(Byte.MAX_VALUE);
		System.out.println(Byte.MIN_VALUE);
		System.out.println(Byte.SIZE);
		System.out.println(Byte.BYTES);
		
		//parseByte =>convert form String to byte value;
		
		String str = obj1.toString();
		System.out.println("converted to string from byte"+str);
		byte b4 = Byte.parseByte(str);
		System.out.println("converted to byte from String"+b4);
		
		System.out.println("--------------Integer--------------");
		
		Integer i1 = 100;
		Integer j1 = 200;
		
		String str1 = i1.toString();
		System.out.println(str1);
		String str2="1000";
		Integer i3 = Integer.getInteger(str2);
		System.out.println(i3);// conversion done in integer object
		int i4 = Integer.parseInt(str1); // conversion done in int variable.
		System.out.println(i3+"     "+i4);
		String i5 = Integer.toBinaryString(10);
		String i6 = Integer.toOctalString(10);
		String i7 = Integer.toHexString(10);
		

		
		
	}
}
