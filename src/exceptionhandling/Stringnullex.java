package exceptionhandling;

public class Stringnullex {
	
	private static boolean resourceReleased = false;
	
	public static int processString(String str) {
		try {
			return str.length();
		}
		finally {
			resourceReleased = true;
			System.out.println("Finally block executed: resourceReleased flag set to " + resourceReleased);
		}
	}

	public static void main(String[] args) {
		String str1 = null;
		System.err.println("starting process");
		
		try {
			processString(str1);
		}catch(NullPointerException e) {
            System.out.println("Caught expected exception in main: " + e);
		}
        System.out.println("Current status of resourceReleased: " + resourceReleased);
	}

}
